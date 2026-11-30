
// Load all patient records for reports
let reportPatients = [];

// Display patient records in report table
function displayReport(patients) {
    const tableBody = document.getElementById("reportTableBody");

    if (!tableBody) return;

    tableBody.innerHTML = "";

    if (!patients || patients.length === 0) {
        tableBody.innerHTML = `
            <tr>
                <td colspan="7" class="text-center">
                    No matching patient records found.
                </td>
            </tr>
        `;
        return;
    }

    patients.forEach(patient => {
        const row = document.createElement("tr");

        const values = [
            patient.patientId ?? patient.PatientID ?? "",
            patient.patientName ?? patient.PatientName ?? "",
            patient.age ?? patient.Age ?? "",
            patient.gender ?? patient.Gender ?? "",
            patient.admissionDate ?? patient.AdmissionDate ?? "",
            patient.ailment ?? patient.Ailment ?? "",
            patient.assignedDoctor ?? patient.AssignedDoctor ?? ""
        ];

        values.forEach(value => {
            const cell = document.createElement("td");
            cell.textContent = value ?? "";
            row.appendChild(cell);
        });

        tableBody.appendChild(row);
    });
}

// Populate ailment and doctor dropdowns
async function initializeReportFilters() {

    const ailmentSelect = document.getElementById("reportAilment");
    const doctorSelect = document.getElementById("reportDoctor");

    if (!ailmentSelect || !doctorSelect) return;

    try {
        ailmentSelect.innerHTML =
            '<option value="">Select Ailment</option>';

        doctorSelect.innerHTML =
            '<option value="">Select Doctor</option>';

        const response = await fetch(API_URL, {
            cache: "no-store"
        });

        if (!response.ok) {
            throw new Error("Unable to load patient records.");
        }

        reportPatients = await response.json();

        const ailments = [...new Set(
            reportPatients
                .map(p => p.ailment ?? p.Ailment)
                .filter(Boolean)
        )].sort();

        const doctors = [...new Set(
            reportPatients
                .map(p => p.assignedDoctor ?? p.AssignedDoctor)
                .filter(Boolean)
        )].sort();

        ailments.forEach(ailment => {
            const option = document.createElement("option");
            option.value = ailment;
            option.textContent = ailment;
            ailmentSelect.appendChild(option);
        });

        doctors.forEach(doctor => {
            const option = document.createElement("option");
            option.value = doctor;
            option.textContent = doctor;
            doctorSelect.appendChild(option);
        });

    } catch (error) {
        showMessage("reportMessage", error.message, "danger");
    }
}

// Automatically show patients by ailment
function getAilmentReport() {

    const ailment = document.getElementById("reportAilment").value;

    if (!ailment) {
        displayReport([]);
        return;
    }

    const filteredPatients = reportPatients.filter(patient =>
        (patient.ailment ?? patient.Ailment) === ailment
    );

    displayReport(filteredPatients);
}

// Automatically show patients by doctor
function getDoctorReport() {

    const doctor = document.getElementById("reportDoctor").value;

    if (!doctor) {
        displayReport([]);
        return;
    }

    const filteredPatients = reportPatients.filter(patient =>
        (patient.assignedDoctor ?? patient.AssignedDoctor) === doctor
    );

    displayReport(filteredPatients);
}

// Admissions by date
function getDateReport() {

    const start = document.getElementById("startDate").value;
    const end = document.getElementById("endDate").value;

    if (!start || !end || start > end) {
        showMessage(
            "reportMessage",
            "Select a valid date range.",
            "danger"
        );
        return;
    }

    fetchReport(
        `${API_URL}/reports/admissions?start=${encodeURIComponent(start)}&end=${encodeURIComponent(end)}`
    );
}

// Load report dropdowns when the page opens
initializeReportFilters();
