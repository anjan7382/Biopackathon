let map, marker;
let currentCity = "";

const params = new URLSearchParams(window.location.search);
const pkg = params.get('pkg') || "PKG-IND-0001";

function initMap(lat = 20.5937, lng = 78.9629) {
    map = new google.maps.Map(document.getElementById("map"), {
        zoom: 5,
        center: { lat, lng }
    });

    marker = new google.maps.Marker({
        position: { lat, lng },
        map: map
    });
}

function saveScan(city) {
    fetch(`/scan?id=${pkg}&city=${city}`, { method: "POST" });
}

function loadData(city) {

    const filter = document.getElementById("timeFilter").value;

    fetch(`/data/${pkg}?city=${city}&filter=${filter}`)
    .then(res => res.json())
    .then(data => {
        document.getElementById("stats").innerText =
            `📍 ${city} | Total: ${data.total} | Selected Time: ${data.filtered}`;
    });
}

window.onload = () => {

    initMap();

    navigator.geolocation.getCurrentPosition((pos) => {

        const lat = pos.coords.latitude;
        const lng = pos.coords.longitude;

        map.setCenter({ lat, lng });
        map.setZoom(10);
        marker.setPosition({ lat, lng });

        const geocoder = new google.maps.Geocoder();

        geocoder.geocode({ location: { lat, lng } }, (res, status) => {
            if (status === "OK") {

                for (let comp of res[0].address_components) {
                    if (comp.types.includes("locality")) {
                        currentCity = comp.long_name;
                    }
                }

                if (currentCity) {
                    saveScan(currentCity);
                    loadData(currentCity);
                }
            }
        });
    });

    const searchBox = new google.maps.places.SearchBox(document.getElementById("searchBox"));

    searchBox.addListener("places_changed", () => {
        const place = searchBox.getPlaces()[0];
        if (!place) return;

        const lat = place.geometry.location.lat();
        const lng = place.geometry.location.lng();

        map.setCenter({ lat, lng });
        marker.setPosition({ lat, lng });

        currentCity = place.name;

        saveScan(currentCity);
        loadData(currentCity);
    });

    document.getElementById("timeFilter").addEventListener("change", () => {
        if (currentCity) loadData(currentCity);
    });
};
