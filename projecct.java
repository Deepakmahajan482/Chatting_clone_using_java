import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class projecct extends JFrame implements ActionListener, KeyListener {
    //They belong to the entire object (not just to one method).
    JPanel p1,p2,p3;
    JTextArea t1;
    JTextField chat;
    JButton sendBtn;
    JButton delete;
    String msg = null;  // <- store last typed message safely

    projecct(String name) {
        setSize(1100, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setTitle("House of Chats");

        // Top panel
        p1 = new JPanel();
        p1.setBackground(new Color(0xdcf8c6));
        SpringLayout layout = new SpringLayout();
        p1.setLayout(layout);
        p1.setPreferredSize(new Dimension(0, 50));
        JLabel l1 = new JLabel(name);
        l1.setFont(new Font("Arial", Font.BOLD, 18));

        ImageIcon icon = new ImageIcon("boyicon.png");
        Image img = icon.getImage();
        Image scaledImg = img.getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImg);
        JLabel label = new JLabel(scaledIcon);
        icon = new ImageIcon("deleteicon.png");
        img = icon.getImage();
        scaledImg = img.getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        scaledIcon = new ImageIcon(scaledImg);
        delete = new JButton(scaledIcon);
        delete.setPreferredSize(new Dimension(50, 0));
        delete.setBackground(new Color(0x075e54));
        delete.addActionListener(this);
        p1.add(label);
        p1.add(l1);
        p1.add(delete);

        // Left profile icon
        layout.putConstraint(SpringLayout.WEST, label, 10, SpringLayout.WEST, p1);
        layout.putConstraint(SpringLayout.NORTH, label, 5, SpringLayout.NORTH, p1);

// Name label
        layout.putConstraint(SpringLayout.WEST, l1, 70, SpringLayout.WEST, p1);
        layout.putConstraint(SpringLayout.NORTH, l1, 10, SpringLayout.NORTH, p1);

// Delete button
        delete.setPreferredSize(new Dimension(50, 50)); // proper size
        layout.putConstraint(SpringLayout.EAST, delete, -10, SpringLayout.EAST, p1);
        layout.putConstraint(SpringLayout.NORTH, delete, 0, SpringLayout.NORTH, p1);

        // Center panel
        p2 = new JPanel(new BorderLayout());
        t1 = new JTextArea();
        t1.setFont(new Font("Consolas", Font.PLAIN, 16));
        t1.setEditable(false);
        t1.setBackground(new Color(0xece5dd));
        p2.add(new JScrollPane(t1), BorderLayout.CENTER);

        // Bottom panel (chat bar)
        p3 = new JPanel(new BorderLayout());
        p3.setPreferredSize(new Dimension(0, 50));

        chat = new JTextField();
        chat.setFont(new Font("Arial", Font.PLAIN, 16));
        chat.addKeyListener(this);
        p3.add(chat, BorderLayout.CENTER);

        icon = new ImageIcon("send icon.jpeg");
        img = icon.getImage();
        scaledImg = img.getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        scaledIcon = new ImageIcon(scaledImg);
        sendBtn = new JButton(scaledIcon);
        sendBtn.setPreferredSize(new Dimension(50, 0));
        sendBtn.setBackground(new Color(0x075e54));
        sendBtn.addActionListener(this);
        p3.add(sendBtn, BorderLayout.EAST);

        // Main layout
        setLayout(new BorderLayout());
        add(p1, BorderLayout.NORTH);
        add(p2, BorderLayout.CENTER);
        add(p3, BorderLayout.SOUTH);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==sendBtn) {
            sending();
        }
        if(e.getSource()==delete){
            new ServerJdbc("server");
            new ServerJdbc("client");
            t1.setText("");
        }
    }

    public void sending() {
        String x = "You : ";
        String s = chat.getText().trim();
        if (!s.isEmpty()) {
            t1.append(x + s + "\n");
            chat.setText("");

            // Store message safely for socket thread
            synchronized (this) {
                msg = s;
            }
        }
    }

    // Thread-safe fetch method for socket
    public String fetchMessage() {
        // We use 'synchronized' so that only one thread can access or fetch 'msg' at a time.
        synchronized (this) {
            if (msg != null && !msg.isEmpty()) {
                String temp = msg;
                msg = null;
                return temp;
            }
            return null;
        }
    }
// 3 key events so we use this and also we keyAdapter
// here jiska matlb hai ki usse bas wohi
//function create karna parega jo chahiye

    @Override
    public void keyTyped(KeyEvent e) {}
    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            sending();
        }
    }
    @Override
    public void keyReleased(KeyEvent e) {}

    public static void main(String[] args) {

    }
}
