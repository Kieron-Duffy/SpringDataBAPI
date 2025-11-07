const newEmployee = {
  firstName: "Maria",
  lastName: "Smith",
  email: "maria.smith@example.com"
};

// Send POST request to your Spring Boot endpoint
fetch("http://localhost:8090/employee/add", {
  method: "POST",
  headers: {
    "Content-Type": "application/json"
  },
  body: JSON.stringify(newEmployee)
})
  .then(response => {
    if (!response.ok) {
      throw new Error(`Server returned ${response.status}`);
    }
    return response.text(); // or response.json() if the server returns JSON
  })
  .then(result => {
    console.log("Server response:", result);
  })
  .catch(error => {
    console.error("Error sending employee data:", error);
  });