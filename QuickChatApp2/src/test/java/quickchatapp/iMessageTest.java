/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package quickchatapp;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Lesedi
 */
public class iMessageTest {
    
    public iMessageTest() {
    }

    @org.junit.jupiter.api.BeforeAll
    public static void setUpClass() throws Exception {
    }

    @org.junit.jupiter.api.AfterAll
    public static void tearDownClass() throws Exception {
    }

    @org.junit.jupiter.api.BeforeEach
    public void setUp() throws Exception {
    }

    @org.junit.jupiter.api.AfterEach
    public void tearDown() throws Exception {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
      public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of checkUsername method, of class iMessage.
     */
    @org.junit.jupiter.api.Test
    public void testCheckUsername() {
        System.out.println("checkUsername");
        String username = "";
        iMessage instance = new iMessage();
        Boolean expResult = null;
        Boolean result = instance.checkUsername(username);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of checkPasswordComplexity method, of class iMessage.
     */
    @org.junit.jupiter.api.Test
    public void testCheckPasswordComplexity() {
        System.out.println("checkPasswordComplexity");
        String password = "";
        iMessage instance = new iMessage();
        Boolean expResult = null;
        Boolean result = instance.checkPasswordComplexity(password);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of checkCellPhone method, of class iMessage.
     */
    @org.junit.jupiter.api.Test
    public void testCheckCellPhone() {
        System.out.println("checkCellPhone");
        String cellphone = "";
        iMessage instance = new iMessage();
        Boolean expResult = null;
        Boolean result = instance.checkCellPhone(cellphone);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of registerUser method, of class iMessage.
     */
    @org.junit.jupiter.api.Test
    public void testRegisterUser() {
        System.out.println("registerUser");
        String firstName = "";
        String lastName = "";
        String cellphone = "";
        String username = "";
        String password = "";
        iMessage instance = new iMessage();
        String expResult = "";
        String result = instance.registerUser(firstName, lastName, cellphone, username, password);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of loginUser method, of class iMessage.
     */
    @org.junit.jupiter.api.Test
    public void testLoginUser() {
        System.out.println("loginUser");
        String username = "";
        String password = "";
        iMessage instance = new iMessage();
        Boolean expResult = null;
        Boolean result = instance.loginUser(username, password);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of returnLoginStatus method, of class iMessage.
     */
    @org.junit.jupiter.api.Test
    public void testReturnLoginStatus() {
        System.out.println("returnLoginStatus");
        iMessage instance = new iMessage();
        String expResult = "";
        String result = instance.returnLoginStatus();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of isRegistered method, of class iMessage.
     */
    @org.junit.jupiter.api.Test
    public void testIsRegistered() {
        System.out.println("isRegistered");
        iMessage instance = new iMessage();
        boolean expResult = false;
        boolean result = instance.isRegistered();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of isLoggedIn method, of class iMessage.
     */
    @org.junit.jupiter.api.Test
    public void testIsLoggedIn() {
        System.out.println("isLoggedIn");
        iMessage instance = new iMessage();
        boolean expResult = false;
        boolean result = instance.isLoggedIn();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setMaxMessages method, of class iMessage.
     */
    @org.junit.jupiter.api.Test
    public void testSetMaxMessages() {
        System.out.println("setMaxMessages");
        int max = 0;
        iMessage instance = new iMessage();
        instance.setMaxMessages(max);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of sendNewMessage method, of class iMessage.
     */
    @org.junit.jupiter.api.Test
    public void testSendNewMessage() {
        System.out.println("sendNewMessage");
        String recipient = "";
        String content = "";
        int actionChoice = 0;
        iMessage instance = new iMessage();
        String expResult = "";
        String result = instance.sendNewMessage(recipient, content, actionChoice);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of displayStoredMessagesSenderRecipient method, of class iMessage.
     */
    @org.junit.jupiter.api.Test
    public void testDisplayStoredMessagesSenderRecipient() {
        System.out.println("displayStoredMessagesSenderRecipient");
        iMessage instance = new iMessage();
        String expResult = "";
        String result = instance.displayStoredMessagesSenderRecipient();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of displayLongestStoredMessage method, of class iMessage.
     */
    @org.junit.jupiter.api.Test
    public void testDisplayLongestStoredMessage() {
        System.out.println("displayLongestStoredMessage");
        iMessage instance = new iMessage();
        String expResult = "";
        String result = instance.displayLongestStoredMessage();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of searchByMessageId method, of class iMessage.
     */
    @org.junit.jupiter.api.Test
    public void testSearchByMessageId() {
        System.out.println("searchByMessageId");
        String messageId = "";
        iMessage instance = new iMessage();
        String expResult = "";
        String result = instance.searchByMessageId(messageId);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of searchMessagesByRecipient method, of class iMessage.
     */
    @org.junit.jupiter.api.Test
    public void testSearchMessagesByRecipient() {
        System.out.println("searchMessagesByRecipient");
        String recipient = "";
        iMessage instance = new iMessage();
        String expResult = "";
        String result = instance.searchMessagesByRecipient(recipient);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of deleteMessageByHash method, of class iMessage.
     */
    @org.junit.jupiter.api.Test
    public void testDeleteMessageByHash() {
        System.out.println("deleteMessageByHash");
        String messageHash = "";
        iMessage instance = new iMessage();
        String expResult = "";
        String result = instance.deleteMessageByHash(messageHash);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of displayStoredMessagesReport method, of class iMessage.
     */
    @org.junit.jupiter.api.Test
    public void testDisplayStoredMessagesReport() {
        System.out.println("displayStoredMessagesReport");
        iMessage instance = new iMessage();
        String expResult = "";
        String result = instance.displayStoredMessagesReport();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of displayFullReport method, of class iMessage.
     */
    @org.junit.jupiter.api.Test
    public void testDisplayFullReport() {
        System.out.println("displayFullReport");
        iMessage instance = new iMessage();
        String expResult = "";
        String result = instance.displayFullReport();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of showRecentMessages method, of class iMessage.
     */
    @org.junit.jupiter.api.Test
    public void testShowRecentMessages() {
        System.out.println("showRecentMessages");
        iMessage instance = new iMessage();
        String expResult = "";
        String result = instance.showRecentMessages();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getTotalMessagesSent method, of class iMessage.
     */
    @org.junit.jupiter.api.Test
    public void testGetTotalMessagesSent() {
        System.out.println("getTotalMessagesSent");
        iMessage instance = new iMessage();
        int expResult = 0;
        int result = instance.getTotalMessagesSent();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getTotalMessagesStored method, of class iMessage.
     */
    @org.junit.jupiter.api.Test
    public void testGetTotalMessagesStored() {
        System.out.println("getTotalMessagesStored");
        iMessage instance = new iMessage();
        int expResult = 0;
        int result = instance.getTotalMessagesStored();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getTotalMessagesDisregarded method, of class iMessage.
     */
    @org.junit.jupiter.api.Test
    public void testGetTotalMessagesDisregarded() {
        System.out.println("getTotalMessagesDisregarded");
        iMessage instance = new iMessage();
        int expResult = 0;
        int result = instance.getTotalMessagesDisregarded();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of populateTestData method, of class iMessage.
     */
    @org.junit.jupiter.api.Test
    public void testPopulateTestData() {
        System.out.println("populateTestData");
        iMessage instance = new iMessage();
        instance.populateTestData();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getStoredMessagesCount method, of class iMessage.
     */
    @org.junit.jupiter.api.Test
    public void testGetStoredMessagesCount() {
        System.out.println("getStoredMessagesCount");
        iMessage instance = new iMessage();
        int expResult = 0;
        int result = instance.getStoredMessagesCount();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getSentMessagesCount method, of class iMessage.
     */
    @org.junit.jupiter.api.Test
    public void testGetSentMessagesCount() {
        System.out.println("getSentMessagesCount");
        iMessage instance = new iMessage();
        int expResult = 0;
        int result = instance.getSentMessagesCount();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getDisregardedMessagesCount method, of class iMessage.
     */
    @org.junit.jupiter.api.Test
    public void testGetDisregardedMessagesCount() {
        System.out.println("getDisregardedMessagesCount");
        iMessage instance = new iMessage();
        int expResult = 0;
        int result = instance.getDisregardedMessagesCount();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getAllMessagesCount method, of class iMessage.
     */
    @org.junit.jupiter.api.Test
    public void testGetAllMessagesCount() {
        System.out.println("getAllMessagesCount");
        iMessage instance = new iMessage();
        int expResult = 0;
        int result = instance.getAllMessagesCount();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getMessageById method, of class iMessage.
     */
    @org.junit.jupiter.api.Test
    public void testGetMessageById() {
        System.out.println("getMessageById");
        String messageId = "";
        iMessage instance = new iMessage();
        Message expResult = null;
        Message result = instance.getMessageById(messageId);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of main method, of class iMessage.
     */
    @org.junit.jupiter.api.Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        iMessage.main(args);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
