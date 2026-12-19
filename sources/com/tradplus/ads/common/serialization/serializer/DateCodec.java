package com.tradplus.ads.common.serialization.serializer;

import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.JSONScanner;
import com.tradplus.ads.common.serialization.parser.deserializer.AbstractDateDeserializer;
import com.tradplus.ads.common.serialization.util.IOUtils;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes4.dex */
public class DateCodec extends AbstractDateDeserializer implements ObjectSerializer {
    public static final DateCodec instance = null;

    static {
        instance = new DateCodec();
    }

    public DateCodec() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v17, types: [T, java.util.Calendar] */
    /* JADX WARN: Type inference failed for: r5v25, types: [T, java.util.Calendar] */
    @Override // com.tradplus.ads.common.serialization.parser.deserializer.AbstractDateDeserializer
    public <T> T cast(DefaultJSONParser r5, Type r6, Object r7, Object r8) {
        if (r8 != 0) goto L6;
        return null;
    L6:
        if ((r8 instanceof Date) == false) goto L9;
        return r8;
    L9:
        if ((r8 instanceof BigDecimal) == false) goto L13;
        return (T) new Date(TypeUtils.longValue((BigDecimal) r8));
    L13:
        if ((r8 instanceof Number) == false) goto L17;
        return (T) new Date(((Number) r8).longValue());
    L17:
        if ((r8 instanceof String) == false) goto L92;
        String r9 = (String) r8;
        if (r9.length() != 0) goto L22;
        return null;
    L22:
        if (r9.length() == 23) goto L24;
    L26:
        JSONScanner r0 = new JSONScanner(r9);
    L88:
        th = move-exception;
        r0.close();
        throw th;
    L28:
        if (r0.scanISO8601DateIfMatch(false) == false) goto L36;
        ?? r10 = (T) r0.getCalendar();
        if (r6 != Calendar.class) goto L33;
        r0.close();
        return r10;
    L33:
        T r11 = (T) r10.getTime();
        r0.close();
        return r11;
    L36:
        r0.close();
        String r1 = r5.getDateFomartPattern();
        if (r9.length() != r1.length()) goto L39;
    L50:
        boolean r2 = true;
    L51:
        if (r2 == false) goto L57;
        return (T) r5.getDateFormat().parse(r9);
    L57:
        if (r9.startsWith("/Date(") == false) goto L62;
        if (r9.endsWith(")/") == false) goto L62;
        r9 = r9.substring(6, r9.length() - 2);
    L62:
        if ("0000-00-00".equals(r9) == false) goto L64;
        return null;
    L64:
        if ("0000-00-00T00:00:00".equalsIgnoreCase(r9) == false) goto L66;
        return null;
    L66:
        if ("0001-01-01T00:00:00+08:00".equalsIgnoreCase(r9) == true) goto L101;
        int r12 = r9.lastIndexOf(124);
        if (r12 <= 20) goto L87;
        TimeZone r13 = TimeZone.getTimeZone(r9.substring(r12 + 1));
        if ("GMT".equals(r13.getID()) == true) goto L87;
        JSONScanner r3 = new JSONScanner(r9.substring(0, r12));
    L83:
        th = move-exception;
        r3.close();
        throw th;
    L74:
        if (r3.scanISO8601DateIfMatch(false) == false) goto L82;
        ?? r14 = (T) r3.getCalendar();
        r14.setTimeZone(r13);     // Catch: Throwable -> L83
        if (r6 != Calendar.class) goto L79;
        r3.close();
        return r14;
    L79:
        T r15 = (T) r14.getTime();
        r3.close();
        return r15;
    L82:
        r3.close();
    L87:
        return (T) new Date(Long.parseLong(r9));
    L101:
        return null;
    L39:
        if (r9.length() != 22) goto L43;
        if (r1.equals("yyyyMMddHHmmssSSSZ") == true) goto L50;
    L43:
        if (r9.indexOf(84) != (-1)) goto L45;
    L49:
        r2 = false;
        goto L51
    L45:
        if (r1.contains("'T'") == false) goto L49;
        if ((r9.length() + 2) != r1.length()) goto L49;
    L24:
        if (r9.endsWith(" 000") == false) goto L26;
        r9 = r9.substring(0, 19);
        goto L26
    L92:
        throw new JSONException("parse error");
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 2;
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public void write(JSONSerializer r17, Object r18, Object r19, Type r20, int r21) {
        SerializeWriter r2 = r17.out;
        if (r18 != null) goto L6;
        r2.writeNull();
        return;
    L6:
        Class<?> r3 = r18.getClass();
        if (r3 != java.sql.Date.class) goto L15;
        long r7 = ((java.sql.Date) r18).getTime();
        if (((r7 + ((long) r17.timeZone.getOffset(r7))) % 86400000) != 0) goto L15;
        if (SerializerFeature.isEnabled(r2.features, r21, SerializerFeature.WriteClassName) == true) goto L15;
        r2.writeString(r18.toString());
        return;
    L15:
        if (r3 != Time.class) goto L29;
        long r11 = ((Time) r18).getTime();
        if ("unixtime".equals(r17.getDateFormatPattern()) == false) goto L21;
        r2.writeLong(r11 / 1000);
        return;
    L21:
        if ("millis".equals(r17.getDateFormatPattern()) == false) goto L25;
        r2.writeLong(r11);
        return;
    L25:
        if (r11 >= 86400000) goto L29;
        r2.writeString(r18.toString());
        return;
    L29:
        if (r3 != Timestamp.class) goto L31;
        int r4 = ((Timestamp) r18).getNanos();
    L33:
        if ((r18 instanceof Date) == false) goto L35;
        Date r6 = (Date) r18;
    L37:
        if ("unixtime".equals(r17.getDateFormatPattern()) == false) goto L41;
        r2.writeLong(r6.getTime() / 1000);
        return;
    L41:
        if ("millis".equals(r17.getDateFormatPattern()) == false) goto L45;
        r2.writeLong(r6.getTime());
        return;
    L45:
        if (r2.isEnabled(SerializerFeature.WriteDateUseDateFormat) == false) goto L55;
        DateFormat r1 = r17.getDateFormat();
        if (r1 != null) goto L52;
        String r5 = r17.getFastJsonConfigDateFormatPattern();
        if (r5 != null) goto L51;
        r5 = JSON.DEFFAULT_DATE_FORMAT;
    L51:
        SimpleDateFormat r8 = new SimpleDateFormat(r5, r17.locale);
        r8.setTimeZone(r17.timeZone);
        r1 = r8;
    L52:
        r2.writeString(r1.format(r6));
        return;
    L55:
        if (r2.isEnabled(SerializerFeature.WriteClassName) == true) goto L57;
    L64:
        long r9 = r6.getTime();
        if (r2.isEnabled(SerializerFeature.UseISO8601DateFormat) == true) goto L67;
        r2.writeLong(r9);
        return;
    L67:
        if (r2.isEnabled(SerializerFeature.UseSingleQuotes) == false) goto L69;
        int r10 = 39;
    L70:
        r2.write(r10);
        Calendar r0 = Calendar.getInstance(r17.timeZone, r17.locale);
        r0.setTimeInMillis(r9);
        int r12 = r0.get(1);
        int r13 = r0.get(2) + 1;
        int r14 = r0.get(5);
        int r15 = r0.get(11);
        int r16 = r0.get(12);
        int r110 = r0.get(13);
        int r111 = r0.get(14);
        if (r4 <= 0) goto L73;
        char[] r112 = "0000-00-00 00:00:00.000000000".toCharArray();
        IOUtils.getChars(r4, 29, r112);
        IOUtils.getChars(r110, 19, r112);
        IOUtils.getChars(r16, 16, r112);
        IOUtils.getChars(r15, 13, r112);
        IOUtils.getChars(r14, 10, r112);
        IOUtils.getChars(r13, 7, r112);
        IOUtils.getChars(r12, 4, r112);
    L82:
        if (r4 <= 0) goto L91;
        int r22 = 0;
    L84:
        if (r22 >= 9) goto L89;
        if (r112[(r112.length - r22) - 1] != '0') goto L89;
        r22 = r22 + 1;
    L89:
        r2.write(r112, 0, r112.length - r22);
        r2.write(r10);
        return;
    L91:
        r2.write(r112);
        float r23 = r0.getTimeZone().getOffset(r0.getTimeInMillis()) / 3600000.0f;
        int r24 = (int) r23;
        if (r24 != 0.0d) goto L95;
        r2.write(90);
    L107:
        r2.write(r10);
        return;
    L95:
        if (r24 <= 9) goto L98;
        r2.write(43);
    L97:
        r2.writeInt(r24);
    L106:
        r2.write(58);
        r2.append(String.format("%02d", new Object[]{Integer.valueOf((int) (Math.abs(r23 - r24) * 60.0f))}));
        goto L107
    L98:
        if (r24 <= 0) goto L101;
        r2.write(43);
        r2.write(48);
        goto L97
    L101:
        if (r24 >= (-9)) goto L104;
        r2.write(45);
    L103:
        r2.writeInt(-r24);
        goto L106
    L104:
        if (r24 >= 0) goto L106;
        r2.write(45);
        r2.write(48);
        goto L103
    L73:
        if (r111 == 0) goto L76;
        char[] r25 = "0000-00-00T00:00:00.000".toCharArray();
        IOUtils.getChars(r111, 23, r25);
        IOUtils.getChars(r110, 19, r25);
        IOUtils.getChars(r16, 16, r25);
        IOUtils.getChars(r15, 13, r25);
        IOUtils.getChars(r14, 10, r25);
        IOUtils.getChars(r13, 7, r25);
        IOUtils.getChars(r12, 4, r25);
        r112 = r25;
        goto L82
    L76:
        if (r110 != 0) goto L80;
        if (r16 != 0) goto L80;
        if (r15 != 0) goto L80;
        char[] r26 = "0000-00-00".toCharArray();
        IOUtils.getChars(r14, 10, r26);
        IOUtils.getChars(r13, 7, r26);
        IOUtils.getChars(r12, 4, r26);
        r112 = r26;
    L80:
        r112 = "0000-00-00T00:00:00".toCharArray();
        IOUtils.getChars(r110, 19, r112);
        IOUtils.getChars(r16, 16, r112);
        IOUtils.getChars(r15, 13, r112);
        IOUtils.getChars(r14, 10, r112);
        IOUtils.getChars(r13, 7, r112);
        IOUtils.getChars(r12, 4, r112);
        goto L82
    L69:
        r10 = 34;
        goto L70
    L57:
        if (r3 == r20) goto L64;
        if (r3 != Date.class) goto L61;
        r2.write("new Date(");
        r2.writeLong(((Date) r18).getTime());
        int r27 = 41;
    L62:
        r2.write(r27);
        return;
    L61:
        r2.write(123);
        r2.writeFieldName(JSON.DEFAULT_TYPE_KEY);
        r17.write(r3.getName());
        r2.writeFieldValue(',', "val", ((Date) r18).getTime());
        r27 = 125;
        goto L62
    L35:
        r6 = TypeUtils.castToDate(r18);
        goto L37
    L31:
        r4 = 0;
        goto L33
    }
}
