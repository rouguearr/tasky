package com.tasky.views;

import com.google.gson.Gson;
import com.tasky.entities.Project;
import com.tasky.entities.User;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ProjectsView extends javax.swing.JFrame {

    private User[] users = new User[0];
    private int selectedProjectId = -1;

    public ProjectsView() {
        initComponents();
        loadUsers();
        loadProjects();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblName = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        lblUser = new javax.swing.JLabel();
        cmbUser = new javax.swing.JComboBox<>();
        btnCreate = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblProjects = new javax.swing.JTable();
        jMenuBar1 = new javax.swing.JMenuBar();
        menuUsers = new javax.swing.JMenu();
        menuProjects = new javax.swing.JMenu();
        menuTasks = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Tasky - Proyectos");

        lblName.setText("Nombre");

        lblUser.setText("Usuario");

        btnCreate.setText("Crear");
        btnCreate.addActionListener(this::btnCreateActionPerformed);

        btnEdit.setText("Editar");
        btnEdit.addActionListener(this::btnEditActionPerformed);

        btnDelete.setText("Eliminar");
        btnDelete.addActionListener(this::btnDeleteActionPerformed);

        tblProjects.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nombre", "Usuario"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblProjects.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblProjectsMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblProjects);

        menuUsers.setText("Usuarios");
        menuUsers.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                menuUsersMouseClicked(evt);
            }
        });
        jMenuBar1.add(menuUsers);

        menuProjects.setText("Proyectos");
        menuProjects.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                menuProjectsMouseClicked(evt);
            }
        });
        jMenuBar1.add(menuProjects);

        menuTasks.setText("Tareas");
        menuTasks.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                menuTasksMouseClicked(evt);
            }
        });
        jMenuBar1.add(menuTasks);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 600, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblName)
                            .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblUser)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(cmbUser, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnCreate)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnEdit)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnDelete)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblName)
                    .addComponent(lblUser))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbUser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCreate)
                    .addComponent(btnEdit)
                    .addComponent(btnDelete))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 280, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnCreateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCreateActionPerformed
        try {
            int userIndex = cmbUser.getSelectedIndex();
            if (txtName.getText().trim().isEmpty() || userIndex < 0) {
                JOptionPane.showMessageDialog(this, "Ingresa un nombre y selecciona un usuario.");
                return;
            }
            Project project = new Project();
            project.setName(txtName.getText().trim());
            project.setUserId(String.valueOf(users[userIndex].getId()));

            Gson gson = new Gson();
            String json = gson.toJson(project);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://127.0.0.1:8000/project/save"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpClient client = HttpClient.newHttpClient();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200 || response.statusCode() == 201) {
                loadProjects();
                txtName.setText("");
                selectedProjectId = -1;
            }
        } catch (IOException | InterruptedException ex) {
            System.err.println("Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnCreateActionPerformed

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditActionPerformed
        try {
            int userIndex = cmbUser.getSelectedIndex();
            if (selectedProjectId == -1 || txtName.getText().trim().isEmpty() || userIndex < 0) {
                JOptionPane.showMessageDialog(this, "Selecciona un proyecto de la tabla.");
                return;
            }
            Project project = new Project();
            project.setId(selectedProjectId);
            project.setName(txtName.getText().trim());
            project.setUserId(String.valueOf(users[userIndex].getId()));

            Gson gson = new Gson();
            String json = gson.toJson(project);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://127.0.0.1:8000/project/update"))
                    .header("Content-Type", "application/json")
                    .PUT(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpClient client = HttpClient.newHttpClient();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                loadProjects();
                txtName.setText("");
                selectedProjectId = -1;
            }
        } catch (IOException | InterruptedException ex) {
            System.err.println("Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnEditActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        try {
            if (selectedProjectId == -1) {
                JOptionPane.showMessageDialog(this, "Selecciona un proyecto de la tabla.");
                return;
            }
            Project project = new Project();
            project.setId(selectedProjectId);

            Gson gson = new Gson();
            String json = gson.toJson(project);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://127.0.0.1:8000/project/delete"))
                    .header("Content-Type", "application/json")
                    .method("DELETE", HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpClient client = HttpClient.newHttpClient();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                loadProjects();
                txtName.setText("");
                selectedProjectId = -1;
            }
        } catch (IOException | InterruptedException ex) {
            System.err.println("Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void tblProjectsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblProjectsMouseClicked
        int row = tblProjects.getSelectedRow();
        if (row >= 0) {
            selectedProjectId = (int) tblProjects.getValueAt(row, 0);
            txtName.setText(tblProjects.getValueAt(row, 1).toString());
            cmbUser.setSelectedItem(tblProjects.getValueAt(row, 2).toString());
        }
    }//GEN-LAST:event_tblProjectsMouseClicked

    private void menuUsersMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_menuUsersMouseClicked
        new UsersView().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_menuUsersMouseClicked

    private void menuProjectsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_menuProjectsMouseClicked
        loadUsers();
        loadProjects();
    }//GEN-LAST:event_menuProjectsMouseClicked

    private void menuTasksMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_menuTasksMouseClicked
        new TasksView().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_menuTasksMouseClicked

    public void loadUsers() {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://127.0.0.1:8000/users"))
                    .GET()
                    .build();

            HttpClient client = HttpClient.newHttpClient();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            Gson gson = new Gson();
            users = gson.fromJson(response.body(), User[].class);

            cmbUser.removeAllItems();
            for (User u : users) {
                cmbUser.addItem(u.getUsername());
            }
        } catch (IOException | InterruptedException ex) {
            System.err.println("Error: " + ex.getMessage());
        }
    }

    public void loadProjects() {
        try {
            DefaultTableModel model = (DefaultTableModel) tblProjects.getModel();
            model.setRowCount(0);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://127.0.0.1:8000/projects"))
                    .GET()
                    .build();

            HttpClient client = HttpClient.newHttpClient();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            Gson gson = new Gson();
            Project[] projects = gson.fromJson(response.body(), Project[].class);

            for (Project p : projects) {
                model.addRow(new Object[]{ p.getId(), p.getName(), p.getUserId() });
            }
        } catch (IOException | InterruptedException ex) {
            System.err.println("Error: " + ex.getMessage());
        }
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new ProjectsView().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCreate;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnEdit;
    private javax.swing.JComboBox<String> cmbUser;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblName;
    private javax.swing.JLabel lblUser;
    private javax.swing.JMenu menuProjects;
    private javax.swing.JMenu menuTasks;
    private javax.swing.JMenu menuUsers;
    private javax.swing.JTable tblProjects;
    private javax.swing.JTextField txtName;
    // End of variables declaration//GEN-END:variables
}
