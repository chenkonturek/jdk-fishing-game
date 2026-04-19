JAVA_HOME ?= /opt/homebrew/opt/openjdk@21
JAVAC     = $(JAVA_HOME)/bin/javac
JAVA      = $(JAVA_HOME)/bin/java

SRC_DIR = src
OUT_DIR = out
SOURCES = $(wildcard $(SRC_DIR)/*.java)
MAIN    = FishingGame

all: compile

compile:
	mkdir -p $(OUT_DIR)
	$(JAVAC) -d $(OUT_DIR) $(SOURCES)

run: compile
	$(JAVA) -cp $(OUT_DIR) $(MAIN)

clean:
	rm -rf $(OUT_DIR)
