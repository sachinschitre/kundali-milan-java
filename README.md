# ✨ Kundali Milan with AI - Java Version

A modern Spring Boot web application that uses local AI (via Ollama) to perform Kundali Milan (Vedic Astrology Compatibility) between two individuals. This Java version provides enterprise-grade performance and scalability while maintaining the same functionality as the Python version.

## 🌟 Features

- **Spring Boot Backend**: Enterprise-grade Java application with Spring Boot 3.2
- **AI-Powered Kundali Matching**: Uses local LLM for privacy and cost-free operation
- **Beautiful Modern UI**: Built with Thymeleaf and Tailwind CSS
- **PDF Export**: Download detailed compatibility reports
- **Responsive Design**: Works on desktop and mobile devices
- **No API Costs**: Completely free to run locally
- **Validation**: Input validation with Jakarta Validation
- **Error Handling**: Comprehensive error handling and user feedback

## 🚀 Quick Start

### Prerequisites

- **Java 17+** (OpenJDK or Oracle JDK)
- **Maven 3.6+**
- **Ollama** (for local AI models)
- **Git**

### 1. Clone the Repository

```bash
git clone https://github.com/sachinschitre/kundali-milan-java.git
cd kundali-milan-java
```

### 2. Build the Project

```bash
# Clean and compile
mvn clean compile

# Run tests
mvn test

# Package the application
mvn package
```

### 3. Install and Configure Ollama

#### Install Ollama

**macOS:**
```bash
brew install ollama
```

**Linux:**
```bash
curl -fsSL https://ollama.ai/install.sh | sh
```

**Windows:**
Download from [https://ollama.ai/download](https://ollama.ai/download)

#### Start Ollama Service

```bash
ollama serve
```

#### Pull a Model

```bash
# Default model (recommended for good balance of speed/quality)
ollama pull llama3

# Alternative models you can try:
ollama pull llama3.1        # Better quality, slower
ollama pull qwen2.5         # Good quality, fast
ollama pull mistral         # Good balance
```

### 4. Run the Application

#### Option 1: Using Maven Spring Boot Plugin

```bash
mvn spring-boot:run
```

#### Option 2: Using JAR file

```bash
# After building with mvn package
java -jar target/kundali-milan-1.0.0.jar
```

#### Option 3: Using IDE

Open the project in your favorite IDE (IntelliJ IDEA, Eclipse, VS Code) and run the `KundaliMilanApplication` class.

The app will be available at: [http://localhost:8080](http://localhost:8080)

## 📱 How to Use

1. **Open the Application**: Navigate to `http://localhost:8080`
2. **Enter Details**: Fill in the birth details for both individuals:
   - Full Name
   - Date of Birth
   - Time of Birth
   - Place of Birth
3. **Generate Report**: Click "🔮 Match Kundalis" to get your compatibility report
4. **Download PDF**: Save your report as a PDF for future reference

## 🔧 Configuration Options

### Application Properties

Edit `src/main/resources/application.properties`:

```properties
# Server Configuration
server.port=8080
server.servlet.context-path=/

# Ollama Configuration
ollama.model=llama3
ollama.host=http://localhost:11434

# Logging
logging.level.com.kundalimilan=DEBUG
```

### Environment Variables

You can also override settings using environment variables:

```bash
export OLLAMA_MODEL=qwen2.5
export SERVER_PORT=9090
mvn spring-boot:run
```

### Available Models

| Model | Size | Speed | Quality | Use Case |
|-------|------|-------|---------|----------|
| `llama3` | ~4GB | Fast | Good | General use, balanced |
| `llama3.1` | ~8GB | Medium | Better | Higher quality reports |
| `qwen2.5` | ~3GB | Fast | Good | Quick responses |
| `mistral` | ~4GB | Fast | Good | Balanced performance |

## 🏗️ Project Structure

```
kundali-milan-java/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/kundalimilan/kundalimilan/
│   │   │       ├── KundaliMilanApplication.java    # Main Spring Boot class
│   │   │       ├── controller/
│   │   │       │   └── KundaliMilanController.java # REST controller
│   │   │       ├── service/
│   │   │       │   └── OllamaService.java         # AI service
│   │   │       ├── model/
│   │   │       │   └── Person.java                # Person entity
│   │   │       └── dto/
│   │   │           ├── KundaliMilanRequest.java   # Request DTO
│   │   │           └── KundaliMilanResponse.java  # Response DTO
│   │   └── resources/
│   │       ├── templates/
│   │       │   └── index.html                     # Thymeleaf template
│   │       └── application.properties             # Configuration
│   └── test/
│       └── java/                                  # Test classes
├── pom.xml                                        # Maven configuration
└── README.md                                      # This file
```

## 🛠️ Development

### Prerequisites for Development

- **Java 17+**
- **Maven 3.6+**
- **IDE** (IntelliJ IDEA, Eclipse, or VS Code)

### Building and Testing

```bash
# Clean and compile
mvn clean compile

# Run tests
mvn test

# Run integration tests
mvn verify

# Package without tests
mvn package -DskipTests

# Install to local repository
mvn install
```

### Adding New Features

1. Fork the repository
2. Create a feature branch: `git checkout -b feature-name`
3. Make your changes
4. Add tests for new functionality
5. Commit: `git commit -m "Add feature description"`
6. Push: `git push origin feature-name`
7. Create a Pull Request

### Code Style

- Follow Java naming conventions
- Use meaningful variable and method names
- Add Javadoc comments for public methods
- Follow Spring Boot best practices

## 🔒 Security & Privacy

- **No API Keys Required**: Uses local AI models
- **Data Privacy**: All processing happens locally
- **No External Calls**: No data sent to third-party services
- **Input Validation**: Comprehensive validation with Jakarta Validation
- **Error Handling**: Secure error messages without information leakage

## 🐛 Troubleshooting

### Common Issues

**1. Port Already in Use**
```
Error: Web server failed to start. Port 8080 was already in use.
```
**Solution**: Change port in `application.properties` or kill existing process

**2. Java Version Issues**
```
Error: Unsupported class file major version
```
**Solution**: Ensure you're using Java 17 or higher

**3. Ollama Connection Error**
```
Error: Failed to connect to Ollama
```
**Solution**: Make sure Ollama is running with `ollama serve`

**4. Model Not Found**
```
Error: model not found
```
**Solution**: Pull the model first: `ollama pull llama3`

**5. Maven Dependencies**
```
Error: Could not resolve dependencies
```
**Solution**: Run `mvn clean install` to refresh dependencies

### Performance Tips

- **Faster Responses**: Use smaller models like `qwen2.5`
- **Better Quality**: Use larger models like `llama3.1`
- **Memory Usage**: Close other applications if using larger models
- **JVM Tuning**: Adjust heap size if needed: `-Xmx2g -Xms1g`

## 📚 Technical Details

### Backend
- **Framework**: Spring Boot 3.2 (Java 17)
- **Build Tool**: Maven
- **AI Integration**: Ollama via WebClient
- **Validation**: Jakarta Validation
- **Template Engine**: Thymeleaf

### Frontend
- **Styling**: Tailwind CSS
- **JavaScript**: Vanilla JS (ES6+)
- **PDF Generation**: jsPDF library
- **Responsive Design**: Mobile-first approach

### AI Model
- **Provider**: Ollama (local)
- **Default Model**: Llama 3
- **Context**: Vedic astrology and compatibility analysis
- **Communication**: HTTP REST API

### Dependencies

| Dependency | Purpose |
|------------|---------|
| `spring-boot-starter-web` | Web application framework |
| `spring-boot-starter-thymeleaf` | Template engine |
| `spring-boot-starter-webflux` | Reactive HTTP client |
| `spring-boot-starter-validation` | Input validation |
| `jackson-databind` | JSON processing |

## 🧪 Testing

### Running Tests

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=KundaliMilanControllerTest

# Run with coverage
mvn test jacoco:report
```

### Test Structure

- **Unit Tests**: Test individual components in isolation
- **Integration Tests**: Test component interactions
- **Controller Tests**: Test REST endpoints
- **Service Tests**: Test business logic

## 🚀 Deployment

### JAR Deployment

```bash
# Build JAR
mvn clean package

# Run JAR
java -jar target/kundali-milan-1.0.0.jar

# Run with custom properties
java -jar target/kundali-milan-1.0.0.jar --ollama.model=qwen2.5
```

### Docker Deployment

```dockerfile
FROM openjdk:17-jre-slim
COPY target/kundali-milan-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

### Production Considerations

- **JVM Tuning**: Optimize heap size and garbage collection
- **Monitoring**: Add health checks and metrics
- **Logging**: Configure appropriate log levels
- **Security**: Review and harden configuration

## 🤝 Contributing

We welcome contributions! Please see our [Contributing Guidelines](CONTRIBUTING.md) for details.

### Development Setup

1. Clone the repository
2. Install Java 17+ and Maven
3. Run `mvn clean install`
4. Start Ollama service
5. Run the application

### Code Review Process

1. Create a feature branch
2. Make your changes
3. Add/update tests
4. Ensure all tests pass
5. Create a pull request
6. Address review feedback

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🙏 Acknowledgments

- **Spring Team**: For the excellent Spring Boot framework
- **Ollama Team**: For providing excellent local AI capabilities
- **Vedic Astrology Community**: For preserving ancient wisdom
- **Open Source Contributors**: For building the tools that make this possible

## 📞 Support

If you encounter any issues:

1. Check the [Issues](https://github.com/sachinschitre/kundali-milan-java/issues) page
2. Create a new issue with detailed information
3. Include your system details, Java version, and error messages
4. Provide Ollama status and model information

## 🔄 Migration from Python Version

If you're migrating from the Python version:

| Feature | Python | Java |
|---------|--------|------|
| **Framework** | Flask | Spring Boot |
| **Package Manager** | pip | Maven |
| **Template Engine** | Jinja2 | Thymeleaf |
| **HTTP Client** | requests | WebClient |
| **Validation** | marshmallow | Jakarta Validation |
| **Port** | 5000 | 8080 |

---

**Made with ❤️ for the Vedic Astrology Community**

*This application is for educational and entertainment purposes. Please consult qualified astrologers for serious life decisions.*
