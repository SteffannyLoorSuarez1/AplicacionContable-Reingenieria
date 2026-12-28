/*    */ package contable;
/*    */ import java.math.BigDecimal;
/*    */ import java.math.RoundingMode;
/*    */ public class Calculadora {
/*    */   public Factura calcular(BigDecimal paramBigDecimal, int paramInt) {
/*  6 */     if (paramBigDecimal.signum() <= 0 || paramInt <= 0) throw new IllegalArgumentException("Ingrese valores positivos."); 
/*  7 */     BigDecimal bigDecimal1 = paramBigDecimal.multiply(BigDecimal.valueOf(paramInt)).setScale(2, RoundingMode.HALF_UP);
/*  8 */     BigDecimal bigDecimal2 = (bigDecimal1.compareTo(new BigDecimal("500")) >= 0) ? new BigDecimal("0.10") : ((bigDecimal1.compareTo(new BigDecimal("100")) >= 0) ? new BigDecimal("0.05") : BigDecimal.ZERO);
/*  9 */     BigDecimal bigDecimal3 = bigDecimal1.multiply(bigDecimal2).setScale(2, RoundingMode.HALF_UP);
/* 10 */     BigDecimal baseImponible = bigDecimal1.subtract(bigDecimal3);
             BigDecimal iva = baseImponible.multiply(new BigDecimal("0.15"))
                     .setScale(2, RoundingMode.HALF_UP);
            return new Factura(bigDecimal1, bigDecimal3, baseImponible, iva);
/*    */   }
/*    */ }


/* Location:              C:\Users\stefy\Downloads\jd-gui-windows-1.6.6\jd-gui-windows-1.6.6\Evaluación sumativa frecuente\AplicacionContable.jar!\contable\Calculadora.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */