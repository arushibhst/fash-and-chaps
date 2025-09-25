package test.nz.ac.wgtn.swen225.lc.fuzz;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

/**
 * Fuzz tests for the application.
 * Generates random sequences of actions to test the robustness of the application module.
 * These tests will be used to help identify and trigger exceptions as the following:
 * - NullPointerException
 * - ArrayIndexOutOfBoundsException
 * - IllegalArgumentException
 * - IllegalStateException
 * - ConcurrentModificationException
 * - StackOverflowError
 * - AssertionError
 * @author Al-Bara Al-Sakkaf
 */

public class FuzzTest {

    @Test
    @Timeout(60)  // max 1 min runtime
    public void testLevel1() {
        // TODO: Once the App/Domain is ready, load level 1 and fuzz it
    }

    @Test
    @Timeout(60)
    public void testLevel2() {
        // TODO: Once the App/Domain is ready, load level 2 and fuzz it
    
    
    
    
    }
}
