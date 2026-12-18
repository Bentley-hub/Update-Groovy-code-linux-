def commands = [
    ['sudo', '-n', 'apt-get', 'update'],
    ['sudo', '-n', 'apt-get', 'upgrade', '-y', '-o', 'Dpkg::Options::=--force-confold'],
    ['sudo', '-n', 'apt-get', 'autoremove', '-y'],
    ['sudo', '-n', 'apt-get', 'clean']
]

def failed = false

commands.each { cmd ->
    out.println("=== Running: ${cmd.join(' ')}")
    def pb = new ProcessBuilder(cmd).redirectErrorStream(true)
    pb.environment().put('DEBIAN_FRONTEND', 'noninteractive')
    def p = pb.start()
    p.inputStream.eachLine { out.println(it) }
    def code = p.waitFor()
    out.println("Exit code: ${code}")
    if (code != 0) { failed = true }
}

if (failed) {
    throw new Exception('apt update/upgrade finished with errors, check the log above')
}
out.println('Update finished successfully.')