const apiUrl = "/api/employees";

const employeeForm = document.querySelector("#employeeForm");
const employeeId = document.querySelector("#employeeId");
const nameInput = document.querySelector("#name");
const salaryInput = document.querySelector("#salary");
const saveBtn = document.querySelector("#saveBtn");
const resetBtn = document.querySelector("#resetBtn");
const message = document.querySelector("#message");
const employeeRows = document.querySelector("#employeeRows");
const keyword = document.querySelector("#keyword");
const searchBtn = document.querySelector("#searchBtn");
const formTitle = document.querySelector("#formTitle");
const countText = document.querySelector("#countText");

employeeForm.addEventListener("submit", (event) => {
    event.preventDefault();
    saveEmployee();
});
resetBtn.addEventListener("click", () => resetForm());
searchBtn.addEventListener("click", () => loadEmployees());
keyword.addEventListener("keydown", (event) => {
    if (event.key === "Enter") {
        loadEmployees();
    }
});

loadEmployees();

async function loadEmployees() {
    try {
        const params = new URLSearchParams({ keyword: keyword.value.trim() });
        const response = await fetch(`${apiUrl}?${params}`);
        if (!response.ok) {
            throw new Error("Could not load employees.");
        }
        renderEmployees(await response.json());
    } catch (error) {
        showMessage(error.message);
    }
}

function renderEmployees(employees) {
    employeeRows.innerHTML = "";
    countText.textContent = `${employees.length} ${employees.length === 1 ? "record" : "records"}`;

    if (employees.length === 0) {
        employeeRows.innerHTML = `<tr><td colspan="4" class="empty">No employees found</td></tr>`;
        return;
    }

    employees.forEach((employee) => {
        const row = document.createElement("tr");
        row.innerHTML = `
            <td>${employee.id}</td>
            <td>${escapeHtml(employee.name)}</td>
            <td>${formatSalary(employee.salary)}</td>
            <td class="right">
                <button type="button" class="small-button" data-id="${employee.id}">Edit</button>
            </td>
        `;
        row.querySelector("button").addEventListener("click", () => editEmployee(employee));
        employeeRows.appendChild(row);
    });
}

async function saveEmployee() {
    const employee = {
        name: nameInput.value.trim(),
        salary: Number(salaryInput.value)
    };

    const error = validateEmployee(employee);
    if (error) {
        showMessage(error);
        return;
    }

    const id = employeeId.value;
    const response = await fetch(id ? `${apiUrl}/${id}` : apiUrl, {
        method: id ? "PUT" : "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(employee)
    });

    if (!response.ok) {
        showMessage(await response.text() || "Could not save employee.");
        return;
    }

    showMessage(id ? "Employee updated successfully." : "Employee added successfully.", true);
    resetForm(false);
    loadEmployees();
}

function editEmployee(employee) {
    employeeId.value = employee.id;
    nameInput.value = employee.name;
    salaryInput.value = employee.salary;
    formTitle.textContent = "Update employee";
    saveBtn.textContent = "Update employee";
    showMessage("");
    nameInput.focus();
}

function resetForm(clearMessage = true) {
    employeeId.value = "";
    employeeForm.reset();
    formTitle.textContent = "Add employee";
    saveBtn.textContent = "Add employee";
    if (clearMessage) {
        showMessage("");
    }
}

function validateEmployee(employee) {
    if (!employee.name) {
        return "Name is required.";
    }
    if (!Number.isFinite(employee.salary) || employee.salary <= 0) {
        return "Salary must be greater than 0.";
    }
    return "";
}

function showMessage(text, success = false) {
    message.textContent = text;
    message.classList.toggle("success", success);
}

function formatSalary(value) {
    return Number(value).toLocaleString("en-US", {
        style: "currency",
        currency: "USD",
        maximumFractionDigits: 2
    });
}

function escapeHtml(value) {
    return String(value)
        .replaceAll("&", "&amp;")
        .replaceAll("<", "&lt;")
        .replaceAll(">", "&gt;")
        .replaceAll('"', "&quot;")
        .replaceAll("'", "&#039;");
}
