package documentundomanagement;

public class DocumentGUI extends javax.swing.JFrame {

    private static final String SEARCH_PLACEHOLDER = "Enter keyword here...";
    private static final String DOCUMENT_PLACEHOLDER = "Start typing your document here...";

    private DocumentManager documentManager;

    // History display (created in code, see buildHistoryPanel)
    private javax.swing.JTextArea txtHistory;

    // Current view of the history: "All" or "Edited", plus the search keyword
    private String currentFilter = "All";
    private String currentKeyword = "";

    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(DocumentGUI.class.getName());

    public DocumentGUI() {
        initComponents();
        setLocationRelativeTo(null);

        // Initialize the document manager
        documentManager = new DocumentManager(100);

        // Build the Action History panel (creates txtHistory)
        buildHistoryPanel();

        // The editor must be editable
        txtDocument.setEditable(true);
        txtDocument.setLineWrap(true);
        txtDocument.setWrapStyleWord(true);

        // Search placeholder
        jTextField1.setText(SEARCH_PLACEHOLDER);

        jTextField1.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent evt) {
                if (jTextField1.getText().equals(SEARCH_PLACEHOLDER)) {
                    jTextField1.setText("");
                }
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent evt) {
                if (jTextField1.getText().trim().isEmpty()) {
                    jTextField1.setText(SEARCH_PLACEHOLDER);
                }
            }
        });

        // Document placeholder
        txtDocument.setText(DOCUMENT_PLACEHOLDER);

        txtDocument.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent evt) {
                if (txtDocument.getText().equals(DOCUMENT_PLACEHOLDER)) {
                    txtDocument.setText("");
                }
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent evt) {
                if (txtDocument.getText().trim().isEmpty()) {
                    txtDocument.setText(DOCUMENT_PLACEHOLDER);
                }
            }
        });

        // Button actions (edit and jTextField1 are already wired in the generated code)
        btnSearch.addActionListener(e -> searchHistory());
        saveEdit.addActionListener(this::btnSaveActionPerformed);
        Undo.addActionListener(this::btnUndoActionPerformed);

        // "All" button
        textdocument.addActionListener(e -> {
            currentFilter = "All";
            refreshHistory();
        });

        // "Clear History" button (the undo stack is not touched)
        btnClear.addActionListener(e -> {
            documentManager.clearHistory();
            txtHistory.setText("");
        });

        // "Log out" button
        logout.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            this.dispose();
        });
    }

    // Rebuilds the inside of the Action History panel:
    // buttons on top, scrollable history text below
    private void buildHistoryPanel() {

        jPanel2.removeAll();
        jPanel2.setLayout(new java.awt.BorderLayout(0, 8));

        javax.swing.JPanel buttonRow = new javax.swing.JPanel(
                new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 6, 6));
        buttonRow.setOpaque(false);
        buttonRow.add(textdocument);
        buttonRow.add(edit);
        buttonRow.add(btnClear);

        txtHistory = new javax.swing.JTextArea();
        txtHistory.setEditable(false);
        txtHistory.setLineWrap(true);
        txtHistory.setWrapStyleWord(true);
        txtHistory.setBackground(new java.awt.Color(248, 232, 232));

        javax.swing.JScrollPane historyScroll = new javax.swing.JScrollPane(txtHistory);
        historyScroll.setBorder(null);

        jPanel2.add(buttonRow, java.awt.BorderLayout.NORTH);
        jPanel2.add(historyScroll, java.awt.BorderLayout.CENTER);
        jPanel2.revalidate();
        jPanel2.repaint();
    }

    // Shows the history for the current filter and search keyword,
    // grouped by day (Today / Yesterday / date), newest first
    private void refreshHistory() {
        txtHistory.setText(
                documentManager.getGroupedHistory(currentFilter, currentKeyword));
        txtHistory.setCaretPosition(0);
    }

    // Search button / Enter in the search box.
    // An empty box clears the search and shows everything again.
    private void searchHistory() {

        String keyword = jTextField1.getText().trim();

        if (keyword.equals(SEARCH_PLACEHOLDER)) {
            keyword = "";
        }

        currentKeyword = keyword;
        refreshHistory();
    }

    @SuppressWarnings("unchecked")

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlSidebar = new javax.swing.JPanel();
        pnlEditor = new javax.swing.JPanel();
        lblEditorTitle = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtDocument = new javax.swing.JTextArea();
        pnlSearch = new javax.swing.JPanel();
        jTextField1 = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        saveEdit = new javax.swing.JButton();
        Undo = new javax.swing.JButton();
        logout = new javax.swing.JButton();
        banner = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        textdocument = new javax.swing.JButton();
        edit = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        background = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnlSidebar.setPreferredSize(new java.awt.Dimension(1000, 650));
        pnlSidebar.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlEditor.setBackground(new java.awt.Color(255, 255, 255));

        lblEditorTitle.setFont(new java.awt.Font("Trebuchet MS", 1, 14)); // NOI18N
        lblEditorTitle.setForeground(new java.awt.Color(51, 51, 51));
        lblEditorTitle.setText("Document Editor");

        txtDocument.setEditable(false);
        txtDocument.setBackground(new java.awt.Color(248, 232, 232));
        txtDocument.setColumns(20);
        txtDocument.setRows(5);
        txtDocument.setText("Type here to begin...");
        jScrollPane1.setViewportView(txtDocument);

        javax.swing.GroupLayout pnlEditorLayout = new javax.swing.GroupLayout(pnlEditor);
        pnlEditor.setLayout(pnlEditorLayout);
        pnlEditorLayout.setHorizontalGroup(
            pnlEditorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlEditorLayout.createSequentialGroup()
                .addGroup(pnlEditorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlEditorLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblEditorTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlEditorLayout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 433, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        pnlEditorLayout.setVerticalGroup(
            pnlEditorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlEditorLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblEditorTitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 326, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(28, Short.MAX_VALUE))
        );

        pnlSidebar.add(pnlEditor, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 180, 470, 400));

        pnlSearch.setBackground(new java.awt.Color(255, 255, 255));

        jTextField1.setBackground(new java.awt.Color(248, 232, 232));
        jTextField1.setText("Search edit history...");
        jTextField1.addActionListener(this::jTextField1ActionPerformed);

        btnSearch.setBackground(new java.awt.Color(140, 140, 211));
        btnSearch.setFont(new java.awt.Font("Lucida Grande", 1, 13)); // NOI18N
        btnSearch.setForeground(new java.awt.Color(255, 255, 255));
        btnSearch.setText("Search");

        saveEdit.setBackground(new java.awt.Color(140, 140, 211));
        saveEdit.setFont(new java.awt.Font("Kannada MN", 1, 12)); // NOI18N
        saveEdit.setForeground(new java.awt.Color(255, 255, 255));
        saveEdit.setText("Save Edit");

        Undo.setFont(new java.awt.Font("Kannada MN", 1, 12)); // NOI18N
        Undo.setText("Undo");
        Undo.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));

        javax.swing.GroupLayout pnlSearchLayout = new javax.swing.GroupLayout(pnlSearch);
        pnlSearch.setLayout(pnlSearchLayout);
        pnlSearchLayout.setHorizontalGroup(
            pnlSearchLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSearchLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(saveEdit)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(Undo, javax.swing.GroupLayout.DEFAULT_SIZE, 76, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 464, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24))
        );
        pnlSearchLayout.setVerticalGroup(
            pnlSearchLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSearchLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(pnlSearchLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(saveEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSearch, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)
                    .addComponent(Undo, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(12, Short.MAX_VALUE))
        );

        pnlSidebar.add(pnlSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, 800, 70));

        logout.setBackground(new java.awt.Color(140, 140, 211));
        logout.setForeground(new java.awt.Color(255, 255, 255));
        logout.setText("Log out");
        pnlSidebar.add(logout, new org.netbeans.lib.awtextra.AbsoluteConstraints(723, 20, 90, -1));

        banner.setIcon(new javax.swing.ImageIcon(getClass().getResource("/documentundomanagement/image/newheader.png"))); // NOI18N
        pnlSidebar.add(banner, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 840, 60));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Trebuchet MS", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(51, 51, 51));
        jLabel1.setText("Action History");

        jPanel2.setBackground(new java.awt.Color(248, 232, 232));

        textdocument.setBackground(new java.awt.Color(140, 140, 211));
        textdocument.setFont(new java.awt.Font("Malayalam MN", 1, 13)); // NOI18N
        textdocument.setForeground(new java.awt.Color(255, 255, 255));
        textdocument.setText("All");

        edit.setBackground(new java.awt.Color(140, 140, 211));
        edit.setFont(new java.awt.Font("Malayalam MN", 1, 13)); // NOI18N
        edit.setForeground(new java.awt.Color(255, 255, 255));
        edit.setText("Edited");
        edit.addActionListener(this::editActionPerformed);

        btnClear.setBackground(new java.awt.Color(140, 140, 211));
        btnClear.setFont(new java.awt.Font("Malayalam MN", 1, 13)); // NOI18N
        btnClear.setText("Clear History");

        jLabel2.setFont(new java.awt.Font("PT Mono", 1, 13)); // NOI18N
        jLabel2.setText("Today");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(textdocument)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(edit)
                        .addGap(18, 18, 18)
                        .addComponent(btnClear)
                        .addGap(16, 16, 16))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(textdocument)
                    .addComponent(edit)
                    .addComponent(btnClear))
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addContainerGap(289, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pnlSidebar.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 180, 300, 400));

        background.setIcon(new javax.swing.ImageIcon(getClass().getResource("/documentundomanagement/image/newbackground.png"))); // NOI18N
        pnlSidebar.add(background, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, -20, 850, 640));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlSidebar, javax.swing.GroupLayout.PREFERRED_SIZE, 833, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlSidebar, javax.swing.GroupLayout.PREFERRED_SIZE, 611, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void editActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editActionPerformed
        // TODO add your handling code here:
        currentFilter = "Edited";
        refreshHistory();
    }

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {
        searchHistory();
    }

    // SAVE EDIT BUTTON
    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {

        String text = txtDocument.getText();

        if (text.trim().isEmpty() || text.equals(DOCUMENT_PLACEHOLDER)) {
            javax.swing.JOptionPane.showMessageDialog(
                    this, "Please enter some document text.");
            return;
        }

        documentManager.editDocument(text);
        refreshHistory();

        javax.swing.JOptionPane.showMessageDialog(
                this, "Your edit has been saved successfully.");
    }

    // UNDO BUTTON
    private void btnUndoActionPerformed(java.awt.event.ActionEvent evt) {

        String previousText = documentManager.undo();

        if (previousText == null) {
            javax.swing.JOptionPane.showMessageDialog(
                    this, "There is nothing to undo.");
            return;
        }

        if (previousText.isEmpty()) {
            txtDocument.setText(DOCUMENT_PLACEHOLDER);
        } else {
            txtDocument.setText(previousText);
        }

        refreshHistory();

        javax.swing.JOptionPane.showMessageDialog(
                this, "Previous document version restored.");
    
    }//GEN-LAST:event_editActionPerformed

     

    // MAIN METHOD
    public static void main(String args[]) {

        try {
            for (javax.swing.UIManager.LookAndFeelInfo info
                    : javax.swing.UIManager.getInstalledLookAndFeels()) {

                if ("Nimbus".equals(info.getName())) {

                    javax.swing.UIManager.setLookAndFeel(
                            info.getClassName());

                    break;
                }
            }

        } catch (ReflectiveOperationException
                | javax.swing.UnsupportedLookAndFeelException ex) {

            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() ->
                new DocumentGUI().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Undo;
    private javax.swing.JLabel background;
    private javax.swing.JLabel banner;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton edit;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JLabel lblEditorTitle;
    private javax.swing.JButton logout;
    private javax.swing.JPanel pnlEditor;
    private javax.swing.JPanel pnlSearch;
    private javax.swing.JPanel pnlSidebar;
    private javax.swing.JButton saveEdit;
    private javax.swing.JButton textdocument;
    private javax.swing.JTextArea txtDocument;
    // End of variables declaration//GEN-END:variables
}
