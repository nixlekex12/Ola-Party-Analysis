package com.tradplus.ads.common.serialization.parser.deserializer;

import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.JSONLexer;
import com.tradplus.ads.common.serialization.parser.JSONScanner;
import com.tradplus.ads.common.serialization.serializer.BeanContext;
import com.tradplus.ads.common.serialization.serializer.ContextObjectSerializer;
import com.tradplus.ads.common.serialization.serializer.JSONSerializer;
import com.tradplus.ads.common.serialization.serializer.ObjectSerializer;
import com.tradplus.ads.common.serialization.serializer.SerializeWriter;
import com.tradplus.ads.common.serialization.serializer.SerializerFeature;
import java.lang.reflect.Type;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.OffsetTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.chrono.ChronoZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes4.dex */
public class Jdk8DateCodec extends ContextObjectDeserializer implements ObjectSerializer, ContextObjectSerializer {
    private static final DateTimeFormatter ISO_FIXED_FORMAT = null;
    private static final DateTimeFormatter defaultFormatter = null;
    private static final DateTimeFormatter defaultFormatter_23 = null;
    private static final DateTimeFormatter formatter_d10_cn = null;
    private static final DateTimeFormatter formatter_d10_de = null;
    private static final DateTimeFormatter formatter_d10_eur = null;
    private static final DateTimeFormatter formatter_d10_in = null;
    private static final DateTimeFormatter formatter_d10_kr = null;
    private static final DateTimeFormatter formatter_d10_tw = null;
    private static final DateTimeFormatter formatter_d10_us = null;
    private static final DateTimeFormatter formatter_d8 = null;
    private static final DateTimeFormatter formatter_dt19_cn = null;
    private static final DateTimeFormatter formatter_dt19_cn_1 = null;
    private static final DateTimeFormatter formatter_dt19_de = null;
    private static final DateTimeFormatter formatter_dt19_eur = null;
    private static final DateTimeFormatter formatter_dt19_in = null;
    private static final DateTimeFormatter formatter_dt19_kr = null;
    private static final DateTimeFormatter formatter_dt19_tw = null;
    private static final DateTimeFormatter formatter_dt19_us = null;
    private static final DateTimeFormatter formatter_iso8601 = null;
    public static final Jdk8DateCodec instance = null;

    static {
        instance = new Jdk8DateCodec();
        defaultFormatter = e.a("yyyy-MM-dd HH:mm:ss");
        defaultFormatter_23 = e.a("yyyy-MM-dd HH:mm:ss.SSS");
        formatter_dt19_tw = e.a("yyyy/MM/dd HH:mm:ss");
        formatter_dt19_cn = e.a("yyyy年M月d日 HH:mm:ss");
        formatter_dt19_cn_1 = e.a("yyyy年M月d日 H时m分s秒");
        formatter_dt19_kr = e.a("yyyy년M월d일 HH:mm:ss");
        formatter_dt19_us = e.a("MM/dd/yyyy HH:mm:ss");
        formatter_dt19_eur = e.a("dd/MM/yyyy HH:mm:ss");
        formatter_dt19_de = e.a("dd.MM.yyyy HH:mm:ss");
        formatter_dt19_in = e.a("dd-MM-yyyy HH:mm:ss");
        formatter_d8 = e.a("yyyyMMdd");
        formatter_d10_tw = e.a("yyyy/MM/dd");
        formatter_d10_cn = e.a("yyyy年M月d日");
        formatter_d10_kr = e.a("yyyy년M월d일");
        formatter_d10_us = e.a("MM/dd/yyyy");
        formatter_d10_eur = e.a("dd/MM/yyyy");
        formatter_d10_de = e.a("dd.MM.yyyy");
        formatter_d10_in = e.a("dd-MM-yyyy");
        ISO_FIXED_FORMAT = f.a(e.a("yyyy-MM-dd HH:mm:ss"), m0.a());
        formatter_iso8601 = e.a("yyyy-MM-dd'T'HH:mm:ss");
    }

    public Jdk8DateCodec() {
    }

    public static Object castToLocalDateTime(Object r0, String r1) {
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r1 != null) goto L7;
        r1 = "yyyy-MM-dd HH:mm:ss";
    L7:
        DateTimeFormatter r2 = e.a(r1);
        return d.a(r0.toString(), r2);
    }

    private void write(SerializeWriter r3, TemporalAccessor r4, String r5) {
        if ("unixtime".equals(r5) == false) goto L13;
        if ((r4 instanceof ChronoZonedDateTime) == false) goto L9;
        r3.writeInt((int) g.a((ChronoZonedDateTime) r4));
        return;
    L9:
        if ((r4 instanceof LocalDateTime) == false) goto L13;
        r3.writeInt((int) j0.a((LocalDateTime) r4, l.a(JSON.defaultTimeZone)).toEpochSecond());
        return;
    L13:
        if ("millis".equals(r5) == false) goto L24;
        Instant r0 = null;
        if ((r4 instanceof ChronoZonedDateTime) == false) goto L18;
        r0 = h.a((ChronoZonedDateTime) r4);
    L20:
        if (r0 == null) goto L24;
        r3.writeLong(k0.a(r0));
        return;
    L18:
        if ((r4 instanceof LocalDateTime) == false) goto L20;
        r0 = j0.a((LocalDateTime) r4, l.a(JSON.defaultTimeZone)).toInstant();
    L24:
        if (r5 != "yyyy-MM-dd'T'HH:mm:ss") goto L26;
        DateTimeFormatter r6 = formatter_iso8601;
    L27:
        r3.writeString(i.a(r6, r4));
        return;
    L26:
        r6 = e.a(r5);
        goto L27
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ContextObjectDeserializer
    public <T> T deserialze(DefaultJSONParser r9, Type r10, Object r11, String r12, int r13) {
        JSONLexer r14 = r9.lexer;
        if (r14.token() != 8) goto L7;
        r14.nextToken();
        return null;
    L7:
        if (r14.token() != 4) goto L113;
        String r15 = r14.stringVal();
        r14.nextToken();
        if (r12 != null) goto L11;
        DateTimeFormatter r16 = null;
    L16:
        if ("".equals(r15) == false) goto L19;
        return null;
    L19:
        if (r10 != LocalDateTime.class) goto L29;
        if (r15.length() == 10) goto L27;
        if (r15.length() == 8) goto L27;
        return (T) parseDateTime(r15, r16);
    L27:
        return (T) o.a(parseLocalDate(r15, r12, r16), LocalTime.MIN);
    L29:
        if (r10 == LocalDate.class) goto L31;
        boolean r6 = true;
        if (r10 != LocalTime.class) goto L58;
        if (r15.length() != 23) goto L40;
        LocalDateTime r17 = c.a(r15);
        return (T) k.a(c0.a(r17), d0.a(r17), j.a(r17), i0.a(r17));
    L40:
        int r18 = 0;
    L42:
        if (r18 >= r15.length()) goto L49;
        char r19 = r15.charAt(r18);
        if (r19 < '0') goto L48;
        if (r19 > '9') goto L48;
        r18 = r18 + 1;
    L48:
        r6 = false;
    L49:
        if (r6 == false) goto L56;
        if (r15.length() <= 8) goto L56;
        if (r15.length() >= 19) goto L56;
        return (T) m.a(b.a(a.a(Long.parseLong(r15)), l.a(JSON.defaultTimeZone)));
    L56:
        return (T) n.a(r15);
    L58:
        if (r10 != ZonedDateTime.class) goto L72;
        if (r16 != defaultFormatter) goto L62;
        r16 = ISO_FIXED_FORMAT;
    L62:
        if (r16 != null) goto L70;
        if (r15.length() > 19) goto L70;
        JSONScanner r110 = new JSONScanner(r15);
        TimeZone r20 = r9.lexer.getTimeZone();
        r110.setTimeZone(r20);
        if (r110.scanISO8601DateIfMatch(false) == false) goto L70;
        return (T) w.a(com.google.firebase.heartbeatinfo.e.a(r110.getCalendar().getTime()), l.a(r20));
    L70:
        return (T) parseZonedDateTime(r15, r16);
    L72:
        if (r10 != OffsetDateTime.class) goto L76;
        return (T) p.a(r15);
    L76:
        if (r10 != OffsetTime.class) goto L80;
        return (T) q.a(r15);
    L80:
        if (r10 != ZoneId.class) goto L84;
        return (T) r.a(r15);
    L84:
        if (r10 != Period.class) goto L88;
        return (T) s.a(r15);
    L88:
        if (r10 != Duration.class) goto L92;
        return (T) t.a(r15);
    L92:
        if (r10 != Instant.class) goto L111;
        int r21 = 0;
    L95:
        if (r21 >= r15.length()) goto L102;
        char r111 = r15.charAt(r21);
        if (r111 < '0') goto L101;
        if (r111 > '9') goto L101;
        r21 = r21 + 1;
    L101:
        r6 = false;
    L102:
        if (r6 == false) goto L110;
        if (r15.length() <= 8) goto L110;
        if (r15.length() >= 19) goto L110;
        return (T) a.a(Long.parseLong(r15));
    L110:
        return (T) u.a(r15);
    L111:
        return null;
    L31:
        if (r15.length() != 23) goto L34;
        LocalDateTime r22 = c.a(r15);
        return (T) b0.a(y.a(r22), z.a(r22), a0.a(r22));
    L34:
        return (T) parseLocalDate(r15, r12, r16);
    L11:
        if ("yyyy-MM-dd HH:mm:ss".equals(r12) == false) goto L13;
        r16 = defaultFormatter;
        goto L16
    L13:
        r16 = e.a(r12);
        goto L16
    L113:
        if (r14.token() != 2) goto L146;
        long r0 = r14.longValue();
        r14.nextToken();
        if ("unixtime".equals(r12) == false) goto L118;
        r0 = r0 * 1000;
    L124:
        if (r10 != LocalDateTime.class) goto L128;
        return (T) b.a(a.a(r0), l.a(JSON.defaultTimeZone));
    L128:
        if (r10 != LocalDate.class) goto L132;
        return (T) x.a(b.a(a.a(r0), l.a(JSON.defaultTimeZone)));
    L132:
        if (r10 != LocalTime.class) goto L136;
        return (T) m.a(b.a(a.a(r0), l.a(JSON.defaultTimeZone)));
    L136:
        if (r10 != ZonedDateTime.class) goto L140;
        return (T) w.a(a.a(r0), l.a(JSON.defaultTimeZone));
    L140:
        if (r10 != Instant.class) goto L144;
        return (T) a.a(r0);
    L144:
        throw new UnsupportedOperationException();
    L118:
        if ("yyyyMMddHHmmss".equals(r12) == false) goto L124;
        int r2 = (int) (r0 / 10000000000L);
        int r23 = (int) ((r0 / 100000000) % 100);
        int r112 = (int) ((r0 / 1000000) % 100);
        int r5 = (int) ((r0 / 10000) % 100);
        int r7 = (int) ((r0 / 100) % 100);
        int r8 = (int) (r0 % 100);
        if (r10 != LocalDateTime.class) goto L124;
        return (T) v.a(r2, r23, r112, r5, r7, r8);
    L146:
        throw new UnsupportedOperationException();
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 4;
    }

    protected LocalDateTime parseDateTime(String r17, DateTimeFormatter r18) {
        boolean r2 = true;
        if (r18 == null) goto L5;
        DateTimeFormatter r5 = r18;
    L65:
        if (r5 != null) goto L87;
        JSONScanner r6 = new JSONScanner(r17);
        if (r6.scanISO8601DateIfMatch(false) == true) goto L69;
        int r7 = 0;
    L72:
        if (r7 >= r17.length()) goto L80;
        char r8 = r17.charAt(r7);
        if (r8 < '0') goto L79;
        if (r8 > '9') goto L79;
        r7 = r7 + 1;
    L79:
        r2 = false;
    L80:
        if (r2 == false) goto L87;
        if (r17.length() <= 8) goto L87;
        if (r17.length() >= 19) goto L87;
        return b.a(a.a(Long.parseLong(r17)), l.a(JSON.defaultTimeZone));
    L69:
        return b.a(l0.a(r6.getCalendar()), m0.a());
    L87:
        if (r5 != null) goto L90;
        return c.a(r17);
    L90:
        return d.a(r17, r5);
    L5:
        if (r17.length() != 19) goto L43;
        char r9 = r17.charAt(4);
        char r10 = r17.charAt(7);
        char r15 = r17.charAt(10);
        char r11 = r17.charAt(13);
        char r12 = r17.charAt(16);
        if (r11 != ':') goto L52;
        if (r12 != ':') goto L52;
        if (r9 != '-') goto L17;
        if (r10 != '-') goto L17;
        if (r15 != 'T') goto L14;
        r5 = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
    L54:
        if (r17.length() < 17) goto L65;
        char r13 = r17.charAt(4);
        if (r13 != 24180) goto L62;
        if (r17.charAt(r17.length() - 1) != 31186) goto L60;
        r5 = formatter_dt19_cn_1;
        goto L65
    L60:
        r5 = formatter_dt19_cn;
        goto L65
    L62:
        if (r13 != 45380) goto L65;
        r5 = formatter_dt19_kr;
        goto L65
    L14:
        if (r15 != ' ') goto L52;
        r5 = defaultFormatter;
    L17:
        if (r9 != '/') goto L20;
        if (r10 != '/') goto L20;
        r5 = formatter_dt19_tw;
    L20:
        char r14 = r17.charAt(0);
        char r16 = r17.charAt(1);
        char r19 = r17.charAt(2);
        char r110 = r17.charAt(3);
        char r111 = r17.charAt(5);
        if (r19 != '/') goto L36;
        if (r111 != '/') goto L36;
        int r112 = ((r110 - '0') * 10) + (r9 - '0');
        if ((((r14 - '0') * 10) + (r16 - '0')) > 12) goto L35;
        if (r112 > 12) goto L30;
        String r20 = Locale.getDefault().getCountry();
        if (r20.equals("US") == true) goto L30;
        if (r20.equals("BR") == true) goto L35;
        if (r20.equals("AU") == false) goto L52;
    L30:
        r5 = formatter_dt19_us;
    L35:
        r5 = formatter_dt19_eur;
    L36:
        if (r19 != '.') goto L39;
        if (r111 != '.') goto L39;
        r5 = formatter_dt19_de;
    L39:
        if (r19 != '-') goto L52;
        if (r111 != '-') goto L52;
        r5 = formatter_dt19_in;
    L52:
        r5 = r18;
        goto L54
    L43:
        if (r17.length() != 23) goto L52;
        char r21 = r17.charAt(4);
        char r22 = r17.charAt(7);
        char r113 = r17.charAt(10);
        char r23 = r17.charAt(13);
        char r24 = r17.charAt(16);
        char r114 = r17.charAt(19);
        if (r23 != ':') goto L52;
        if (r24 != ':') goto L52;
        if (r21 != '-') goto L52;
        if (r22 != '-') goto L52;
        if (r113 != ' ') goto L52;
        if (r114 != '.') goto L52;
        r5 = defaultFormatter_23;
        goto L54
    }

    protected LocalDate parseLocalDate(String r13, String r14, DateTimeFormatter r15) {
        if (r15 == null) goto L4;
    L62:
        if (r15 != null) goto L65;
        return e0.a(r13);
    L65:
        return f0.a(r13, r15);
    L4:
        if (r13.length() != 8) goto L6;
        r15 = formatter_d8;
    L6:
        boolean r2 = false;
        if (r13.length() != 10) goto L37;
        char r16 = r13.charAt(4);
        char r6 = r13.charAt(7);
        if (r16 != '/') goto L12;
        if (r6 != '/') goto L12;
        r15 = formatter_d10_tw;
    L12:
        char r7 = r13.charAt(0);
        char r8 = r13.charAt(1);
        char r9 = r13.charAt(2);
        char r10 = r13.charAt(3);
        char r11 = r13.charAt(5);
        if (r9 != '/') goto L29;
        if (r11 != '/') goto L29;
        int r12 = ((r10 - '0') * 10) + (r16 - '0');
        if ((((r7 - '0') * 10) + (r8 - '0')) > 12) goto L27;
        if (r12 > 12) goto L22;
        String r17 = Locale.getDefault().getCountry();
        if (r17.equals("US") == true) goto L22;
        if (r17.equals("BR") == true) goto L27;
        if (r17.equals("AU") == false) goto L37;
    L22:
        r15 = formatter_d10_us;
    L27:
        r15 = formatter_d10_eur;
    L29:
        if (r9 != '.') goto L33;
        if (r11 != '.') goto L33;
        r15 = formatter_d10_de;
    L33:
        if (r9 != '-') goto L37;
        if (r11 != '-') goto L37;
        r15 = formatter_d10_in;
    L37:
        if (r13.length() < 9) goto L45;
        char r18 = r13.charAt(4);
        if (r18 != 24180) goto L43;
        DateTimeFormatter r19 = formatter_d10_cn;
    L41:
        r15 = r19;
        goto L45
    L43:
        if (r18 != 45380) goto L45;
        r19 = formatter_d10_kr;
    L45:
        int r110 = 0;
    L47:
        if (r110 >= r13.length()) goto L54;
        char r1 = r13.charAt(r110);
        if (r1 < '0') goto L55;
        if (r1 > '9') goto L55;
        r110 = r110 + 1;
    L55:
        if (r2 == false) goto L62;
        if (r13.length() <= 8) goto L62;
        if (r13.length() >= 19) goto L62;
        return x.a(b.a(a.a(Long.parseLong(r13)), l.a(JSON.defaultTimeZone)));
    L54:
        r2 = true;
        goto L55
    }

    protected ZonedDateTime parseZonedDateTime(String r16, DateTimeFormatter r17) {
        if (r17 != null) goto L74;
        boolean r4 = false;
        if (r16.length() != 19) goto L45;
        char r1 = r16.charAt(4);
        char r7 = r16.charAt(7);
        char r9 = r16.charAt(10);
        char r10 = r16.charAt(13);
        char r11 = r16.charAt(16);
        if (r10 != ':') goto L45;
        if (r11 != ':') goto L45;
        if (r1 != '-') goto L19;
        if (r7 != '-') goto L19;
        if (r9 != 'T') goto L16;
        DateTimeFormatter r2 = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
    L47:
        if (r16.length() < 17) goto L57;
        char r3 = r16.charAt(4);
        if (r3 != 24180) goto L55;
        if (r16.charAt(r16.length() - 1) != 31186) goto L53;
        r2 = formatter_dt19_cn_1;
        goto L57
    L53:
        r2 = formatter_dt19_cn;
        goto L57
    L55:
        if (r3 != 45380) goto L57;
        r2 = formatter_dt19_kr;
    L57:
        int r5 = 0;
    L59:
        if (r5 >= r16.length()) goto L66;
        char r8 = r16.charAt(r5);
        if (r8 < '0') goto L67;
        if (r8 > '9') goto L67;
        r5 = r5 + 1;
    L67:
        if (r4 == true) goto L69;
    L75:
        if (r2 != null) goto L78;
        return g0.a(r16);
    L78:
        return h0.a(r16, r2);
    L69:
        if (r16.length() <= 8) goto L75;
        if (r16.length() >= 19) goto L75;
        return w.a(a.a(Long.parseLong(r16)), l.a(JSON.defaultTimeZone));
    L66:
        r4 = true;
        goto L67
    L16:
        if (r9 != ' ') goto L45;
        r2 = defaultFormatter;
    L19:
        if (r1 != '/') goto L22;
        if (r7 != '/') goto L22;
        r2 = formatter_dt19_tw;
    L22:
        char r12 = r16.charAt(0);
        char r13 = r16.charAt(1);
        char r14 = r16.charAt(2);
        char r15 = r16.charAt(3);
        char r18 = r16.charAt(5);
        if (r14 != '/') goto L39;
        if (r18 != '/') goto L39;
        int r19 = ((r15 - '0') * 10) + (r1 - '0');
        if ((((r12 - '0') * 10) + (r13 - '0')) > 12) goto L37;
        if (r19 > 12) goto L32;
        String r6 = Locale.getDefault().getCountry();
        if (r6.equals("US") == true) goto L32;
        if (r6.equals("BR") == true) goto L37;
        if (r6.equals("AU") == false) goto L45;
    L32:
        r2 = formatter_dt19_us;
    L37:
        r2 = formatter_dt19_eur;
    L39:
        if (r14 != '.') goto L42;
        if (r18 != '.') goto L42;
        r2 = formatter_dt19_de;
    L42:
        if (r14 != '-') goto L45;
        if (r18 != '-') goto L45;
        r2 = formatter_dt19_in;
    L45:
        r2 = r17;
        goto L47
    L74:
        r2 = r17;
        goto L75
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ContextObjectSerializer
    public void write(JSONSerializer r1, Object r2, BeanContext r3) {
        TemporalAccessor r4 = (TemporalAccessor) r2;
        write(r1.out, r4, r3.getFormat());
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public void write(JSONSerializer r3, Object r4, Object r5, Type r6, int r7) {
        SerializeWriter r8 = r3.out;
        if (r4 != null) goto L5;
        r8.writeNull();
        return;
    L5:
        if (r6 != null) goto L8;
        r6 = r4.getClass();
    L8:
        if (r6 != LocalDateTime.class) goto L30;
        SerializerFeature r9 = SerializerFeature.UseISO8601DateFormat;
        int r0 = r9.getMask();
        LocalDateTime r10 = (LocalDateTime) r4;
        String r1 = r3.getDateFormatPattern();
        if (r1 == null) goto L12;
    L27:
        if (r1 == null) goto L29;
        write(r8, r10, r1);
        return;
    L29:
        r8.writeLong(k0.a(j0.a(r10, l.a(JSON.defaultTimeZone)).toInstant()));
        return;
    L12:
        if ((r7 & r0) == 0) goto L14;
    L26:
        r1 = "yyyy-MM-dd'T'HH:mm:ss";
        goto L27
    L14:
        if (r3.isEnabled(r9) == true) goto L26;
        if (r3.isEnabled(SerializerFeature.WriteDateUseDateFormat) == false) goto L19;
        r1 = JSON.DEFFAULT_DATE_FORMAT;
        goto L27
    L19:
        int r11 = i0.a(r10);
        if (r11 == 0) goto L26;
        if ((r11 % 1000000) != 0) goto L25;
        r1 = "yyyy-MM-dd'T'HH:mm:ss.SSS";
        goto L27
    L25:
        r1 = "yyyy-MM-dd'T'HH:mm:ss.SSSSSSSSS";
        goto L27
    L30:
        r8.writeString(r4.toString());
    }
}
