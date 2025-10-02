document.addEventListener('DOMContentLoaded', () => {
    const cityInput = document.getElementById("cityInput");
    const daysInput = document.getElementById("daysInput");
    const searchBtn = document.getElementById("searchBtn");
    const weatherContainer = document.getElementById("weatherContainer");

    // Weather icons matching the reference design
    const weatherIcons = {
        "Sunny": `<svg viewBox="0 0 100 100"><defs><radialGradient id="sunGrad" cx="50%" cy="50%" r="50%" fx="50%" fy="50%"><stop offset="0%" style="stop-color:rgb(255,235,59);stop-opacity:1" /><stop offset="100%" style="stop-color:rgb(255,160,0);stop-opacity:1" /></radialGradient></defs><circle cx="50" cy="50" r="28" fill="url(#sunGrad)"/></svg>`,
        "Cloudy": `<svg viewBox="0 0 100 100"><path d="M 85.1 69.9 C 85.1 69.9 92 65.5 92 57.7 C 92 49.8 85.1 44.4 85.1 44.4 C 85.1 32.8 74.3 27 63.5 32.4 C 60.1 22.1 46.9 17 38 24.3 C 29.1 17 15.9 22.1 12.5 32.4 C 1.7 27 -9.1 32.8 -9.1 44.4 C -9.1 44.4 -16 49.8 -16 57.7 C -16 65.5 -9.1 69.9 -9.1 69.9" transform="translate(58, 25) scale(0.9)" fill="#FFFFFF"/></svg>`,
        "Rainy": `<svg viewBox="0 0 100 100"><g transform="translate(0, -10)"><path d="M 85.1 69.9 C 85.1 69.9 92 65.5 92 57.7 C 92 49.8 85.1 44.4 85.1 44.4 C 85.1 32.8 74.3 27 63.5 32.4 C 60.1 22.1 46.9 17 38 24.3 C 29.1 17 15.9 22.1 12.5 32.4 C 1.7 27 -9.1 32.8 -9.1 44.4 C -9.1 44.4 -16 49.8 -16 57.7 C -16 65.5 -9.1 69.9 -9.1 69.9" transform="translate(58, 25) scale(0.9)" fill="#FFFFFF"/><circle cx="35" cy="80" r="5" fill="#4297D7"/><circle cx="50" cy="80" r="5" fill="#4297D7"/><circle cx="65" cy="80" r="5" fill="#4297D7"/></g></svg>`,
        "Thunderstorm": `<svg viewBox="0 0 100 100"><g transform="translate(0, -10)"><path d="M 85.1 69.9 C 85.1 69.9 92 65.5 92 57.7 C 92 49.8 85.1 44.4 85.1 44.4 C 85.1 32.8 74.3 27 63.5 32.4 C 60.1 22.1 46.9 17 38 24.3 C 29.1 17 15.9 22.1 12.5 32.4 C 1.7 27 -9.1 32.8 -9.1 44.4 C -9.1 44.4 -16 49.8 -16 57.7 C -16 65.5 -9.1 69.9 -9.1 69.9" transform="translate(58, 25) scale(0.9)" fill="#5a6675"/><polygon points="40,65 58,65 45,85 55,85 35,105 42,80 32,80" fill="#FFEB3B"/></g></svg>`,
        "Default": `<svg viewBox="0 0 100 100"><circle cx="50" cy="50" r="28" fill="#FFFFFF"/></svg>`
    };

    function getIconSVG(condition) {
        const lowerCaseCondition = condition.toLowerCase();
        if (lowerCaseCondition.includes("thunder")) return weatherIcons["Thunderstorm"];
        if (lowerCaseCondition.includes("rain") || lowerCaseCondition.includes("drizzle")) return weatherIcons["Rainy"];
        if (lowerCaseCondition.includes("cloud") || lowerCaseCondition.includes("overcast") || lowerCaseCondition.includes("fog") || lowerCaseCondition.includes("mist")) return weatherIcons["Cloudy"];
        if (lowerCaseCondition.includes("clear") || lowerCaseCondition.includes("sunny")) return weatherIcons["Sunny"];
        return weatherIcons["Cloudy"]; // Default icon
    }

    function getCardClass(condition) {
        const lowerCaseCondition = condition.toLowerCase();
        if (lowerCaseCondition.includes("thunder")) return "card-thunderstorm";
        if (lowerCaseCondition.includes("rain") || lowerCaseCondition.includes("drizzle")) return "card-rainy";
        if (lowerCaseCondition.includes("cloud") || lowerCaseCondition.includes("overcast")) return "card-cloudy";
        if (lowerCaseCondition.includes("clear") || lowerCaseCondition.includes("sunny")) return "card-sunny";
        return "card-cloudy"; // Default
    }

    function displayWeather(data) {
        weatherContainer.innerHTML = ""; // Clear previous results

        if (!data.daytemp || data.daytemp.length === 0) {
            weatherContainer.innerHTML = `<div class="error-state">No forecast data available</div>`;
            return;
        }

        data.daytemp.forEach((dayData, index) => {
            const date = new Date(dayData.date);
            // Get full day name and convert to uppercase 3-letter abbreviation
            const dayName = date.toLocaleDateString('en-US', { weekday: 'long' }).toUpperCase().substring(0, 3);
            
            // Your API only provides one general condition. We will use it for all cards.
            const condition = data.weatherResponse.condition || "Cloudy";
            const iconSVG = getIconSVG(condition);
            const cardClass = getCardClass(condition);

            const card = document.createElement("div");
            card.classList.add("weather-card", cardClass);
            
            card.innerHTML = `
                <div class="day">${dayName}</div>
                <div class="weather-icon">${iconSVG}</div>
                <div class="temperature">${Math.round(dayData.max_temp)}°</div>
            `;

            // Add fade-in animation
            card.style.animation = `fadeIn 0.5s ease-in ${index * 0.1}s forwards`;
            card.style.opacity = '0';
            
            weatherContainer.appendChild(card);
        });
    }

    async function getWeather(city, days) {
        weatherContainer.innerHTML = `<div class="loading-state">🔍 Loading weather data...</div>`;
        searchBtn.disabled = true;

        try {
            const url = `http://localhost:8080/weather/forecast?city=${encodeURIComponent(city)}&days=${days}`;
            const response = await fetch(url);

            if (!response.ok) throw new Error(`City not found or server error.`);
            
            const data = await response.json();
            if (!data || !data.daytemp || data.daytemp.length === 0) throw new Error("No forecast data available.");
            
            displayWeather(data);

        } catch (error) {
            weatherContainer.innerHTML = `<div class="error-state">❌ ${error.message}</div>`;
        } finally {
            searchBtn.disabled = false;
        }
    }

    searchBtn.addEventListener("click", () => {
        const city = cityInput.value.trim();
        const days = parseInt(daysInput.value) || 5;

        if (!city) {
            weatherContainer.innerHTML = `<div class="error-state">⚠️ Please enter a city name</div>`;
            return;
        }

        if (days < 1 || days > 7) {
            weatherContainer.innerHTML = `<div class="error-state">⚠️ Please enter days between 1 and 7</div>`;
            return;
        }

        getWeather(city, days);
    });

    cityInput.addEventListener("keypress", (event) => {
        if (event.key === "Enter") searchBtn.click();
    });

    daysInput.addEventListener("keypress", (event) => {
        if (event.key === "Enter") searchBtn.click();
    });
});