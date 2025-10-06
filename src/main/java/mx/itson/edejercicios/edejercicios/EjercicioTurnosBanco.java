/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package mx.itson.edejercicios.edejercicios;

import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author dag13
 */
public class EjercicioTurnosBanco extends javax.swing.JFrame {
    
//Variables globales
//public static ArrayList<Turno> listaClientes = new ArrayList<>();
int clienteSeleccionado;

/*public Turno cliente = new Turno(); //Necesario constructor vacío en clase Turno
public static AddTurno ventanaAddTurno = new AddTurno();
public static String nombreCliente = "";
public static String numeroCliente = "";*/

    /**
     * Creates new form EjercicioTurnosBanco
     */
    public EjercicioTurnosBanco() {
        initComponents();
        btnAtender.setEnabled(false);
        //Para que la tabla tenga el nombre de las columnas al iniciar el programa
        this.llenarTabla();
    }
    
    public void atenderCliente(){
        if(!AddCliente.listaClientesAddTurno.isEmpty()){
            //Se elimina el primer cliente de la lista
            AddCliente.listaClientesAddTurno.remove(0);
            //Se vuelve a llenar la tabla para que se reflejen los cambios
            this.llenarTabla();
        }
    }
    
    public void llenarTabla(){
        /* -- Pasos --
        1.- Crear modelo de datos para la tabla
        2.- Crear columnas de la tabla
        3.- Iterar el ArrayList de clientes
        4.- Por cada elemento en el ArrayList, crear un nuevo Row en el modelo de la tabla
        5.- Agregar modelo a la tabla   */
        //JTable - Elemento visual de la tabla
        //modelo - Los datos de la tabla (columnas y filas)
        
        //1.-Crear modelo de datos para la tabla
        DefaultTableModel datosTabla = new DefaultTableModel();
        
        //2.- Agregar columnas al modelo de la tabla
        datosTabla.addColumn("Turno");
        datosTabla.addColumn("Nombre");
        
        //3.- Iterar el Arraylist de listaClientes
        for(Turno t: AddCliente.listaClientesAddTurno){
            //4.- Por cada turno en la lista, crear nuevo Row en el modelo
            datosTabla.addRow(new Object[]{ t.getNumero(), t.getCliente() });
        }
        
        //5.- Agregar modelo a la tabla
        tblClientes.setModel(datosTabla);
        
        //Si la lista no está vacía, se coloca atributos del primer elemento de la lista en los labels:
        if(!AddCliente.listaClientesAddTurno.isEmpty()){
            lblTurno.setText(AddCliente.listaClientesAddTurno.get(0).numero);
            lblNombre.setText(AddCliente.listaClientesAddTurno.get(0).cliente);
            btnAtender.setEnabled(true);
        }
        //De lo contrario, se coloca "Turno" y "Nombre" en labels y se deshabilita: "btnAtender"
        else{
            lblTurno.setText("Turno");
            lblNombre.setText("Nombre");
            btnAtender.setEnabled(false);
        }
    }
    
    public void agregarTurno(){
        //Se crea una nueva instancia de la clase AddCliente
        AddCliente ventanaAddCliente = new AddCliente(this, true);
        //PARENT -> ventana que la invocó (this)
        //modal o no -> que se bloquee la ventana principal (true)
        
        ventanaAddCliente.setVisible(true);
        this.llenarTabla();
                
        /*
        for(Turno c: ventanaAddCliente.listaClientesAddTurno){
            listaClientes.add(c);

        }
        Se añaden el número de turno y el nombre del cliente:
        //cliente.setNumero(tfTurno.getText());
        //cliente.setCliente(tfNombre.getText());
        
        //Se añade el cliente a la lista
        //listaClientes.add(cliente);
        
        //Se imprime en consola el turno y el nombre del cliente
        for(Turno t: listaClientes){
            System.out.println(t);
        }
        lblNombreCola1.setText(nombreCliente);
        lblTurnoCola1.setText(numeroCliente);*/
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        lblVentanilla = new javax.swing.JLabel();
        lblAtendiendo = new javax.swing.JLabel();
        lblTurno = new javax.swing.JLabel();
        lblNombre = new javax.swing.JLabel();
        btnAtender = new javax.swing.JButton();
        btnAgregarTurno = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblClientes = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(102, 102, 102));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 51, Short.MAX_VALUE)
        );

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        lblVentanilla.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblVentanilla.setForeground(new java.awt.Color(0, 0, 0));
        lblVentanilla.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblVentanilla.setText("Ventanilla 1");

        lblAtendiendo.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblAtendiendo.setForeground(new java.awt.Color(0, 0, 0));
        lblAtendiendo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAtendiendo.setText("Atendiendo:");

        lblTurno.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblTurno.setForeground(new java.awt.Color(0, 0, 0));
        lblTurno.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTurno.setText("A025");

        lblNombre.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblNombre.setForeground(new java.awt.Color(0, 0, 0));
        lblNombre.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNombre.setText("Nombre");

        btnAtender.setBackground(new java.awt.Color(51, 153, 255));
        btnAtender.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnAtender.setForeground(new java.awt.Color(255, 255, 255));
        btnAtender.setText("Atender");
        btnAtender.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAtenderActionPerformed(evt);
            }
        });

        btnAgregarTurno.setBackground(new java.awt.Color(51, 153, 255));
        btnAgregarTurno.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnAgregarTurno.setForeground(new java.awt.Color(255, 255, 255));
        btnAgregarTurno.setText("Agregar Turno");
        btnAgregarTurno.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarTurnoActionPerformed(evt);
            }
        });

        tblClientes.setBackground(new java.awt.Color(255, 255, 255));
        tblClientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "Turno", "Nombre"
            }
        ));
        jScrollPane1.setViewportView(tblClientes);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblTurno, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnAtender, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnAgregarTurno, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(46, 46, 46)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblVentanilla, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblAtendiendo, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 116, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 251, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(60, 60, 60))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap(41, Short.MAX_VALUE)
                .addComponent(lblVentanilla, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(lblAtendiendo, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(lblTurno, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 40, Short.MAX_VALUE)
                .addComponent(lblNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(75, 75, 75)
                .addComponent(btnAtender)
                .addGap(18, 18, 18)
                .addComponent(btnAgregarTurno)
                .addGap(49, 49, 49))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 310, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(63, 63, 63))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAgregarTurnoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarTurnoActionPerformed
        this.agregarTurno();
    }//GEN-LAST:event_btnAgregarTurnoActionPerformed

    private void btnAtenderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAtenderActionPerformed
        this.atenderCliente();
    }//GEN-LAST:event_btnAtenderActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(EjercicioTurnosBanco.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(EjercicioTurnosBanco.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(EjercicioTurnosBanco.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(EjercicioTurnosBanco.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new EjercicioTurnosBanco().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregarTurno;
    private javax.swing.JButton btnAtender;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblAtendiendo;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblTurno;
    private javax.swing.JLabel lblVentanilla;
    private javax.swing.JTable tblClientes;
    // End of variables declaration//GEN-END:variables
}
