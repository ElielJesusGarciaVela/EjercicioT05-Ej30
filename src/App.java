public class App {
    public static void main(String[] args) throws Exception {
        // Dias de la semana para poder comparar
        String lunes = "lunes";
        String martes = "martes";
        String miercoles = "miércoles";
        String jueves = "jueves";
        String viernes = "viernes";
        String sabado = "sábado";
        String domingo = "domingo";
        // Primer dia y hora introducido por el usuario
        String dia1 = "";
        int hora1 = 0;
        // Segundo dia y hora introducido por el usuario
        String dia2 = "";
        int hora2 = 0;
        // Horas en un día
        int horasEnUnDia = 24;
        // Variable correcto para confirmar que los datos son correctos
        boolean correcto = false;
        // Posicion de los días para poder comparar y comprobar que el segundo día es
        // posterior al primero
        int posicionD1 = 0;
        int posicionD2 = 0;
        while (!correcto) {
            try {
                System.out.println("Por favor, introduzca la primera hora.");
                dia1 = System.console().readLine("Día: ");
                if (dia1.equals(lunes) || dia1.equals(martes) || dia1.equals(miercoles) || dia1.equals(jueves)
                        || dia1.equals(viernes)
                        || dia1.equals(sabado)
                        || dia1.equals(domingo)) {

                    correcto = true;

                } else {
                    System.out.printf("No se ha introducido correctamente el día de la semana.\n" +
                            "Los días válidos son: " + "%s, " + "%s, " + "%s, " + "%s, " + "%s, " + "%s " + "y "
                            + "%s.\n",
                            lunes, martes, miercoles, jueves, viernes, sabado, domingo);
                }
                // Switch para asignar posicion a dia 1
                switch (dia1) {
                    case "lunes" -> posicionD1 = 1;
                    case "martes" -> posicionD1 = 2;
                    case "miércoles" -> posicionD1 = 3;
                    case "jueves" -> posicionD1 = 4;
                    case "viernes" -> posicionD1 = 5;
                    case "sábado" -> posicionD1 = 6;
                    case "domingo" -> posicionD1 = 7;
                    default -> posicionD1 = 1;
                }
                // Fin del switch
            } catch (NumberFormatException ex) {
                System.out.println("Introduzca una hora valida.");
            } catch (Exception e) {
                System.out.println("Ha ocurrido un error inesperado.");
            }
        }
        correcto = false;
        while (!correcto) {
            try {
                hora1 = Integer.parseInt(System.console().readLine("Hora: "));
                if (hora1 < 0 || hora1 > 24) {
                    System.out.println("No se ha introducido correctamente la hora del día.");
                    System.out.println("Las horas válidas están entre 0 y 23");
                    correcto = false;
                } else
                    correcto = true;
            } catch (NumberFormatException ex) {
                System.out.println("Por favor introduzca un número");
            } catch (Exception e) {
                System.out.println("Ha ocurrido un error inesperado.");
            }
        }
        correcto = false;
        while (!correcto) {
            try {
                System.out.println("Por favor, introduzca la segunda hora.");
                dia2 = System.console().readLine("Día: ");
                if (dia2.equals(lunes) || dia2.equals(martes) || dia2.equals(miercoles) || dia2.equals(jueves)
                        || dia2.equals(viernes)
                        || dia2.equals(sabado)
                        || dia2.equals(domingo)) {

                    correcto = true;

                } else {
                    System.out.printf("No se ha introducido correctamente el día de la semana.\n" +
                            "Los días válidos son: " + "%s, " + "%s, " + "%s, " + "%s, " + "%s, " + "%s " + "y "
                            + "%s.\n",
                            lunes, martes, miercoles, jueves, viernes, sabado, domingo);
                }
                // Switch para asignar posicion a dia 2
                switch (dia2) {
                    case "lunes" -> posicionD2 = 1;
                    case "martes" -> posicionD2 = 2;
                    case "miércoles" -> posicionD2 = 3;
                    case "jueves" -> posicionD2 = 4;
                    case "viernes" -> posicionD2 = 5;
                    case "sábado" -> posicionD2 = 6;
                    case "domingo" -> posicionD2 = 7;
                    default -> posicionD2 = 1;
                }
                // Fin del switch
                if (posicionD1 > posicionD2) {
                    System.out.println("El segundo día debe ser posterior al primero.");
                    correcto = false;
                }
            } catch (NumberFormatException ex) {
                System.out.println("Introduzca una hora valida.");
            } catch (Exception e) {
                System.out.println("Ha ocurrido un error inesperado.");
            }
        }
        correcto = false;
        while (!correcto) {
            try {
                hora2 = Integer.parseInt(System.console().readLine("Hora: "));
                if (hora2 < 0 || hora2 > 24) {
                    System.out.println("No se ha introducido correctamente la hora del día.");
                    System.out.println("Las horas válidas están entre 0 y 23");
                    correcto = false;
                } else
                    correcto = true;
            } catch (NumberFormatException ex) {
                System.out.println("Por favor introduzca un número");
            } catch (Exception e) {
                System.out.println("Ha ocurrido un error inesperado.");
            }
        }
        int aux1 = hora1;
        int aux2 = hora2;
        int cantSumaResta = 0;
        int calculo = 0;
        if (hora1 < hora2) {
            while (aux1 < aux2) {
                aux1++;
                cantSumaResta++;
            }
            calculo = (((horasEnUnDia * posicionD2) - (horasEnUnDia * posicionD1)) + cantSumaResta);
        } else if (hora1 > hora2) {
            while (aux2 < aux1) {
                aux2++;
                cantSumaResta++;
            }
            calculo = (((horasEnUnDia * posicionD2) - (horasEnUnDia * posicionD1)) - cantSumaResta);
        }
        System.out.println("Entre las " + hora1 + ":00h del " + dia1 + " y las " + hora2 + ":00h del " + dia2 + " hay "
                + calculo + " hora/s");
    }
}
