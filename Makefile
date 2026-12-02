.PHONY: run
run:
	@mvn -q compile exec:java -Dexec.args="$(day) $(part)"

# Starts the program paused, waiting for IntelliJ to attach ("Attach debugger" run configuration).
.PHONY: debug
debug:
	@mvn -q compile
	@MAVEN_OPTS="-agentlib:jdwp=transport=dt_socket,server=y,suspend=y,address=5005" \
		mvn -q exec:java -Dexec.args="$(day) $(part)"
