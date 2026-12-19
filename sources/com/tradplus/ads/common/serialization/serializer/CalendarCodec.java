package com.tradplus.ads.common.serialization.serializer;

import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.JSONLexer;
import com.tradplus.ads.common.serialization.parser.deserializer.ContextObjectDeserializer;
import com.tradplus.ads.common.serialization.util.IOUtils;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;

/* JADX INFO: loaded from: classes4.dex */
public class CalendarCodec extends ContextObjectDeserializer implements ObjectSerializer, ContextObjectSerializer {
    public static final CalendarCodec instance = null;
    private DatatypeFactory dateFactory;

    static {
        instance = new CalendarCodec();
    }

    public CalendarCodec() {
    }

    public XMLGregorianCalendar createXMLGregorianCalendar(Calendar r3) {
        if (this.dateFactory != null) goto L10;
        this.dateFactory = DatatypeFactory.newInstance();     // Catch: DatatypeConfigurationException -> L6
    L6:
        e = move-exception;
        throw new IllegalStateException("Could not obtain an instance of DatatypeFactory.", e);
    L10:
        return this.dateFactory.newXMLGregorianCalendar((GregorianCalendar) r3);
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ContextObjectDeserializer, com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser r7, Type r8, Object r9) {
        return (T) deserialze(r7, r8, r9, null, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3, types: [T, java.util.Calendar] */
    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ContextObjectDeserializer
    public <T> T deserialze(DefaultJSONParser r7, Type r8, Object r9, String r10, int r11) {
        T r12 = (T) DateCodec.instance.deserialze(r7, r8, r9, r10, r11);
        if ((r12 instanceof Calendar) == false) goto L5;
        return r12;
    L5:
        Date r13 = (Date) r12;
        if (r13 != null) goto L9;
        return null;
    L9:
        JSONLexer r14 = r7.lexer;
        ?? r15 = (T) Calendar.getInstance(r14.getTimeZone(), r14.getLocale());
        r15.setTime(r13);
        if (r8 == XMLGregorianCalendar.class) goto L12;
        return r15;
    L12:
        return (T) createXMLGregorianCalendar((GregorianCalendar) r15);
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 2;
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ContextObjectSerializer
    public void write(JSONSerializer r4, Object r5, BeanContext r6) {
        SerializeWriter r0 = r4.out;
        String r7 = r6.getFormat();
        Calendar r8 = (Calendar) r5;
        if (r7.equals("unixtime") == false) goto L6;
        r0.writeInt((int) (r8.getTimeInMillis() / 1000));
        return;
    L6:
        SimpleDateFormat r1 = new SimpleDateFormat(r7);
        r1.setTimeZone(r4.timeZone);
        r0.writeString(r1.format(r8.getTime()));
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public void write(JSONSerializer r18, Object r19, Object r20, Type r21, int r22) {
        SerializeWriter r2 = r18.out;
        if (r19 != null) goto L7;
        r2.writeNull();
        return;
    L7:
        if ((r19 instanceof XMLGregorianCalendar) == false) goto L9;
        Calendar r1 = ((XMLGregorianCalendar) r19).toGregorianCalendar();
    L11:
        if (r2.isEnabled(SerializerFeature.UseISO8601DateFormat) == true) goto L13;
        r18.write(r1.getTime());
        return;
    L13:
        if (r2.isEnabled(SerializerFeature.UseSingleQuotes) == false) goto L15;
        char r0 = '\'';
    L16:
        r2.append(r0);
        int r4 = r1.get(1);
        int r5 = r1.get(2) + 1;
        int r6 = r1.get(5);
        int r7 = r1.get(11);
        int r8 = r1.get(12);
        int r10 = r1.get(13);
        int r11 = r1.get(14);
        if (r11 == 0) goto L20;
        char[] r14 = "0000-00-00T00:00:00.000".toCharArray();
        IOUtils.getChars(r11, 23, r14);
        IOUtils.getChars(r10, 19, r14);
        IOUtils.getChars(r8, 16, r14);
        IOUtils.getChars(r7, 13, r14);
        IOUtils.getChars(r6, 10, r14);
        IOUtils.getChars(r5, 7, r14);
        IOUtils.getChars(r4, 4, r14);
    L25:
        r2.write(r14);
        float r3 = r1.getTimeZone().getOffset(r1.getTimeInMillis()) / 3600000.0f;
        int r9 = (int) r3;
        if (r9 != 0.0d) goto L29;
        r2.write(90);
    L41:
        r2.append(r0);
        return;
    L29:
        if (r9 <= 9) goto L33;
        r2.write(43);
    L31:
        r2.writeInt(r9);
    L40:
        r2.write(58);
        r2.append(String.format("%02d", new Object[]{Integer.valueOf((int) ((r3 - r9) * 60.0f))}));
        goto L41
    L33:
        if (r9 <= 0) goto L36;
        r2.write(43);
        r2.write(48);
        goto L31
    L36:
        if (r9 >= (-9)) goto L38;
        r2.write(45);
        goto L31
    L38:
        if (r9 >= 0) goto L40;
        r2.write(45);
        r2.write(48);
        r2.writeInt(-r9);
        goto L40
    L20:
        if (r10 != 0) goto L24;
        if (r8 != 0) goto L24;
        if (r7 != 0) goto L24;
        r14 = "0000-00-00".toCharArray();
        IOUtils.getChars(r6, 10, r14);
        IOUtils.getChars(r5, 7, r14);
        IOUtils.getChars(r4, 4, r14);
    L24:
        r14 = "0000-00-00T00:00:00".toCharArray();
        IOUtils.getChars(r10, 19, r14);
        IOUtils.getChars(r8, 16, r14);
        IOUtils.getChars(r7, 13, r14);
        IOUtils.getChars(r6, 10, r14);
        IOUtils.getChars(r5, 7, r14);
        IOUtils.getChars(r4, 4, r14);
        goto L25
    L15:
        r0 = '\"';
        goto L16
    L9:
        r1 = (Calendar) r19;
        goto L11
    }
}
