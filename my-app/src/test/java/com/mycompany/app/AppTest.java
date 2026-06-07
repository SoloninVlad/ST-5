package com.mycompany.app;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

  private static final double EPS = 1e-6;

  @Test
  public void testSqrtOf1() {
    Sqrt s = new Sqrt(1.0);
    assertEquals(1.0, s.calc(), EPS);
  }

  @Test
  public void testSqrtOf4() {
    Sqrt s = new Sqrt(4.0);
    assertEquals(2.0, s.calc(), EPS);
  }

  @Test
  public void testSqrtOf9() {
    Sqrt s = new Sqrt(9.0);
    assertEquals(3.0, s.calc(), EPS);
  }

  @Test
  public void testSqrtOf2() {
    Sqrt s = new Sqrt(2.0);
    assertEquals(Math.sqrt(2.0), s.calc(), EPS);
  }

  @Test
  public void testSqrtOf0_25() {
    Sqrt s = new Sqrt(0.25);
    assertEquals(0.5, s.calc(), EPS);
  }

  @Test
  public void testSqrtOf100() {
    Sqrt s = new Sqrt(100.0);
    assertEquals(10.0, s.calc(), EPS);
  }

  @Test
  public void testAverage() {
    Sqrt s = new Sqrt(1.0);
    assertEquals(3.0, s.average(2.0, 4.0), EPS);
  }

  @Test
  public void testAverageSymmetric() {
    Sqrt s = new Sqrt(1.0);
    assertEquals(s.average(2.0, 4.0), s.average(4.0, 2.0), EPS);
  }

  @Test
  public void testGoodTrue() {
    Sqrt s = new Sqrt(4.0);
    assertTrue(s.good(2.0, 4.0));
  }

  @Test
  public void testGoodFalse() {
    Sqrt s = new Sqrt(4.0);
    assertFalse(s.good(1.0, 4.0));
  }

  @Test
  public void testImprove() {
    Sqrt s = new Sqrt(4.0);
    double improved = s.improve(1.0, 4.0);
    assertTrue(improved > 1.0 && improved < 4.0);
  }

  @Test
  public void testIter() {
    Sqrt s = new Sqrt(9.0);
    assertEquals(3.0, s.iter(1.0, 9.0), EPS);
  }

  @Test
  public void testCalcMatchesMathSqrt() {
    double[] values = {2.0, 3.0, 5.0, 7.0, 16.0, 25.0};
    for (double v : values) {
      Sqrt s = new Sqrt(v);
      assertEquals(Math.sqrt(v), s.calc(), EPS);
    }
  }
}
