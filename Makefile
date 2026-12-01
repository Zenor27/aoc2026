.PHONY: run
run:
	@mvn -q compile exec:java -Dexec.args="$(day) $(part)"
