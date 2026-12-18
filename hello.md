Your problem is that **Java 25's compiler switched successfully, but Java 25's runtime did not**. We need to configure both alternatives together and make switching automatic.

I'll give you a permanent setup with two simple commands:

- `java21` → switches both Java and Javac to version 21.
- `java25` → switches both Java and Javac to version 25.

## **Step 1. First, verify Java 25 JDK is installed**

Run:

```
ls -l /usr/lib/jvm/java-25-openjdk-amd64/bin/java
ls -l /usr/lib/jvm/java-25-openjdk-amd64/bin/javac
```

If both files exist, continue. If `javac` is missing, install it:

```
sudo apt update
sudo apt install -y openjdk-25-jdk
```

## **Step 2. Register both Java versions**

Copy this entire block:

```
sudo update-alternatives --install /usr/bin/java java /usr/lib/jvm/temurin-21-jdk-amd64/bin/java 2112

sudo update-alternatives --install /usr/bin/javac javac /usr/lib/jvm/temurin-21-jdk-amd64/bin/javac 2112

sudo update-alternatives --install /usr/bin/java java /usr/lib/jvm/java-25-openjdk-amd64/bin/java 2511

sudo update-alternatives --install /usr/bin/javac javac /usr/lib/jvm/java-25-openjdk-amd64/bin/javac 2511
```

## **Step 3. Configure JAVA_HOME automatically**

Run:

```
sudo tee /etc/profile.d/java.sh > /dev/null <<'EOF'
export JAVA_HOME="$(dirname "$(dirname "$(readlink -f /usr/bin/javac)")")"
export PATH="$JAVA_HOME/bin:$PATH"
EOF
```

## **Step 4. Create permanent switching commands**

Run this complete block:

```
cat >> ~/.bashrc <<'EOF'

# Switch to Eclipse Temurin Java 21 LTS
java21() {
    sudo update-alternatives --set java /usr/lib/jvm/temurin-21-jdk-amd64/bin/java &&
    sudo update-alternatives --set javac /usr/lib/jvm/temurin-21-jdk-amd64/bin/javac &&
    source /etc/profile.d/java.sh &&
    java --version &&
    javac --version
}

# Switch to OpenJDK Java 25 LTS
java25() {
    sudo update-alternatives --set java /usr/lib/jvm/java-25-openjdk-amd64/bin/java &&
    sudo update-alternatives --set javac /usr/lib/jvm/java-25-openjdk-amd64/bin/javac &&
    source /etc/profile.d/java.sh &&
    java --version &&
    javac --version
}

EOF

source ~/.bashrc
```

## **Step 5. Now switching is easy!**

**Switch to Java 21**

Temurin LTS

```
java21
```

**Switch to Java 25**

OpenJDK LTS

```
java25
```

Each command automatically switches the runtime, compiler and `JAVA_HOME`.

## **Step 6. Verify everything**

After running `java25`, execute:

```
echo "$JAVA_HOME"
java --version
javac --version
readlink -f "$(which java)"
readlink -f "$(which javac)"
```

Repeat after running `java21`.

Your expected configuration:

| Check     | Java 21    | Java 25    |
| --------- | ---------- | ---------- |
| Runtime   | 21         | 25         |
| Compiler  | 21         | 25         |
| JAVA_HOME | Temurin 21 | OpenJDK 25 |

**One important note:** These shortcuts work in Bash terminals. Applications launched from the desktop, such as VS Code, may have their own configured JDK. Set the project JDK separately in your IDE if needed.



run cmmd:
javac HelloWorld.java
java HelloWorld



