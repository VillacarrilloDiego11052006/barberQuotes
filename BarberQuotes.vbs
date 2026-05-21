Set shell = CreateObject("WScript.Shell")
Set fso = CreateObject("Scripting.FileSystemObject")

ruta = fso.GetParentFolderName(WScript.ScriptFullName)
shell.CurrentDirectory = ruta

shell.Run "javaw -jar ""BarberQuotes.jar""", 0, False