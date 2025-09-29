# Spring Boot File Upload & Download

This project demonstrates:
- Uploading **single or multiple files** to a server directory
- Downloading files via REST endpoint

## How to Run
```bash
./mvnw spring-boot:run

# Example Upload
curl -F "files=@/path/photo.jpg" -F "files=@/path/doc.pdf" http://localhost:8080/files/upload

# Example Download
curl -O http://localhost:8080/files/download/photo.jpg


Note: uploads/ folder is created automatically at project root.