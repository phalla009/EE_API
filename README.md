# EE_API (Earth Engine API) 🌍

គម្រោងនេះគឺជា Backend API ដែលបង្កើតឡើងសម្រាប់ធ្វើការជាមួយ **Google Earth Engine (GEE)** ដើម្បីទាញយក និងវិភាគទិន្នន័យពីផ្កាយរណប។

## 📂 រចនាសម្ព័ន្ធគម្រោង (Project Structure)

រចនាសម្ព័ន្ធនៃ Folder ត្រូវបានរៀបចំតាមស្តង់ដារ ដើម្បីងាយស្រួលក្នុងការគ្រប់គ្រង និងពង្រីក (Scalability):

```text
EE_API/
├── src/
│   ├── config/         # ការកំណត់សម្រាប់ Database និង Earth Engine Auth
│   ├── controllers/    # អ្នកគ្រប់គ្រង Request និង Response (Logic flow)
│   ├── middleware/     # ការពារ Route (Auth) និងឆែកកំហុស (Error Handling)
│   ├── models/         # ទម្រង់ទិន្នន័យ (Database Schemas)
│   ├── routes/         # កំណត់ឈ្មោះ API Endpoints (e.g., /api/data)
│   ├── services/       # កន្លែងសរសេរ Code វិភាគទិន្នន័យ Earth Engine ផ្ទាល់
│   └── utils/          # មុខងារជំនួយផ្សេងៗ (Helpers/Formatters)
├── .env                # កន្លែងទុក API Keys និងលេខសម្ងាត់ (Private)
├── .gitignore          # បញ្ជី File ដែលមិនត្រូវ Push ទៅ GitHub
├── package.json        # បញ្ជីបណ្ណាល័យ (Dependencies) និង Scripts
└── README.md           # ឯកសារណែនាំអំពីគម្រោង
