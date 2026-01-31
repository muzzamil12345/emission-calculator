function showOptions() {
  const vehicle = document.getElementById("vehicle").value;
  const extra = document.getElementById("extra-options");
  extra.innerHTML = "";

  if (["car","bike","train","bus","aeroplane"].includes(vehicle)) {
    extra.innerHTML += `
      <label for="passengers">Number of Passengers:</label>
      <input type="number" id="passengers" placeholder="Enter passengers">
    `;
  }

  if (vehicle === "car") {
    extra.innerHTML += `
      <label for="trips">Number of Trips (Office Cab):</label>
      <input type="number" id="trips" placeholder="Trips per day">
    `;
  }

  if (["train","bus","aeroplane"].includes(vehicle)) {
    extra.innerHTML += `
      <label for="tripsDaily">Trips Daily:</label>
      <input type="number" id="tripsDaily" placeholder="Trips per day">

      <label for="tripsMonthly">Trips Monthly:</label>
      <input type="number" id="tripsMonthly" placeholder="Trips per month">

      <label for="tripsYearly">Trips Yearly:</label>
      <input type="number" id="tripsYearly" placeholder="Trips per year">
    `;
  }
}

async function calculateEmission() {
  const vehicle = document.getElementById("vehicle").value;
  const distance = parseFloat(document.getElementById("distance").value);
  const days = parseFloat(document.getElementById("days").value) || 30;
  const passengers = parseFloat(document.getElementById("passengers")?.value) || 1;
  const trips = parseFloat(document.getElementById("trips")?.value) || 1;
  const tripsDaily = parseFloat(document.getElementById("tripsDaily")?.value) || 0;
  const tripsMonthly = parseFloat(document.getElementById("tripsMonthly")?.value) || 0;
  const tripsYearly = parseFloat(document.getElementById("tripsYearly")?.value) || 0;

  const payload = { vehicle, distance, passengers, trips, tripsDaily, tripsMonthly, tripsYearly, days };

  try {
    const response = await fetch("http://localhost:8080/api/emission", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(payload)
    });

    const data = await response.json();

    document.getElementById("result").innerHTML = `
   Vehicle: ${data.vehicle}<br>
   Distance: ${data.distance} km<br>
   Passengers: ${data.passengers}<br>
   Working Days: ${data.days}<br><br>
   <strong>Total CO₂ Emissions:</strong> ${data.co2e.toFixed(2)} ${data.co2e_unit}<br>
   <strong>Per Passenger:</strong> ${data.emission_per_passenger.toFixed(2)} ${data.co2e_unit}<br>
   <strong>Per Day:</strong> ${data.emission_per_day.toFixed(2)} ${data.co2e_unit}<br>
   <strong>Per Week:</strong> ${data.emission_per_week.toFixed(2)} ${data.co2e_unit}<br>
   <strong>Per Month:</strong> ${data.emission_per_month.toFixed(2)} ${data.co2e_unit}<br>
   <strong>Per Trip:</strong> ${data.emission_per_trip.toFixed(2)} ${data.co2e_unit}<br>
`;


  } catch (error) {
    document.getElementById("result").innerHTML = `<p style="color:red;">Error: ${error}</p>`;
  }
}
