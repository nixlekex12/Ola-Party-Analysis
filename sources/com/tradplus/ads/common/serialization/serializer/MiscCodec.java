package com.tradplus.ads.common.serialization.serializer;

import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.JSONObject;
import com.tradplus.ads.common.serialization.JSONPath;
import com.tradplus.ads.common.serialization.JSONStreamAware;
import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.JSONLexer;
import com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer;
import com.tradplus.ads.common.serialization.util.IOUtils;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.io.File;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Currency;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.regex.Pattern;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes4.dex */
public class MiscCodec implements ObjectSerializer, ObjectDeserializer {
    private static boolean FILE_RELATIVE_PATH_SUPPORT;
    public static final MiscCodec instance = null;
    private static Method method_paths_get;
    private static boolean method_paths_get_error;

    static {
        instance = new MiscCodec();
        method_paths_get_error = false;
        FILE_RELATIVE_PATH_SUPPORT = "true".equals(IOUtils.getStringProperty("fastjson.deserializer.fileRelativePathSupport"));
    }

    public MiscCodec() {
    }

    private static String toString(Node r3) {
        Transformer r0 = TransformerFactory.newInstance().newTransformer();     // Catch: TransformerException -> L4
        DOMSource r1 = new DOMSource(r3);     // Catch: TransformerException -> L4
        StringWriter r4 = new StringWriter();     // Catch: TransformerException -> L4
        r0.transform(r1, new StreamResult(r4));     // Catch: TransformerException -> L4
        return r4.toString();
    L4:
        e = move-exception;
        throw new JSONException("xml node to string error", e);
    }

    /* JADX WARN: Type inference failed for: r10v41, types: [T, java.text.DateFormat, java.text.SimpleDateFormat] */
    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser r10, Type r11, Object r12) {
        JSONLexer r0 = r10.lexer;
        InetAddress r6 = null;
        int r7 = 0;
        if (r11 != InetSocketAddress.class) goto L26;
        if (r0.token() != 8) goto L8;
        r0.nextToken();
        return null;
    L8:
        r10.accept(12);
    L9:
        String r13 = r0.stringVal();
        r0.nextToken(17);
        if (r13.equals("address") == false) goto L12;
        r10.accept(17);
        r6 = (InetAddress) r10.parseObject(InetAddress.class);
    L21:
        if (r0.token() != 16) goto L23;
        r0.nextToken();
        goto L9
    L23:
        r10.accept(13);
        return (T) new InetSocketAddress(r6, r7);
    L12:
        boolean r14 = r13.equals("port");
        r10.accept(17);
        if (r14 == true) goto L15;
        r10.parse();
        goto L21
    L15:
        if (r0.token() != 2) goto L18;
        int r15 = r0.intValue();
        r0.nextToken();
        r7 = r15;
        goto L21
    L18:
        throw new JSONException("port is not int");
    L26:
        if (r10.resolveStatus != 2) goto L36;
        r10.resolveStatus = 0;
        r10.accept(16);
        if (r0.token() != 4) goto L35;
        if ("val".equals(r0.stringVal()) == false) goto L33;
        r0.nextToken();
        r10.accept(17);
        Object r1 = r10.parse();
        r10.accept(13);
    L37:
        if (r1 != null) goto L40;
        String r2 = null;
    L42:
        if (r2 != null) goto L44;
    L146:
        return null;
    L44:
        if (r2.length() == 0) goto L146;
        if (r11 != UUID.class) goto L51;
        return (T) UUID.fromString(r2);
    L51:
        if (r11 != URI.class) goto L55;
        return (T) URI.create(r2);
    L55:
        if (r11 != URL.class) goto L62;
        return (T) new URL(r2);
    L58:
        e = move-exception;
        throw new JSONException("create url error", e);
    L62:
        if (r11 != Pattern.class) goto L66;
        return (T) Pattern.compile(r2);
    L66:
        if (r11 != Locale.class) goto L70;
        return (T) TypeUtils.toLocale(r2);
    L70:
        if (r11 != SimpleDateFormat.class) goto L74;
        ?? r16 = (T) new SimpleDateFormat(r2, r0.getLocale());
        r16.setTimeZone(r0.getTimeZone());
        return r16;
    L74:
        if (r11 != InetAddress.class) goto L76;
    L167:
        return (T) InetAddress.getByName(r2);
    L143:
        e = move-exception;
        throw new JSONException("deserialize inet adress error", e);
    L76:
        if (r11 == Inet4Address.class) goto L167;
        if (r11 == Inet6Address.class) goto L167;
        if (r11 != File.class) goto L92;
        if (r2.indexOf("..") < 0) goto L90;
        if (FILE_RELATIVE_PATH_SUPPORT == true) goto L90;
        throw new JSONException("file relative path not support.");
    L90:
        return (T) new File(r2);
    L92:
        if (r11 != TimeZone.class) goto L96;
        return (T) TimeZone.getTimeZone(r2);
    L96:
        if ((r11 instanceof ParameterizedType) == false) goto L99;
        r11 = ((ParameterizedType) r11).getRawType();
    L99:
        if (r11 != Class.class) goto L103;
        return (T) TypeUtils.loadClass(r2, r10.getConfig().getDefaultClassLoader(), false);
    L103:
        if (r11 != Charset.class) goto L107;
        return (T) Charset.forName(r2);
    L107:
        if (r11 != Currency.class) goto L111;
        return (T) Currency.getInstance(r2);
    L111:
        if (r11 != JSONPath.class) goto L115;
        return (T) new JSONPath(r2);
    L115:
        if ((r11 instanceof Class) == false) goto L140;
        String r17 = ((Class) r11).getName();
        if (r17.equals("java.nio.file.Path") == false) goto L138;
    L133:
        e = move-exception;
        throw new JSONException("Path deserialize erorr", e);
    L136:
        method_paths_get_error = true;
    L130:
        e = move-exception;
        throw new JSONException("Path deserialize erorr", e);
    L120:
        if (method_paths_get == null) goto L122;
    L124:
        Method r3 = method_paths_get;     // Catch: InvocationTargetException -> L130 IllegalAccessException -> L133 NoSuchMethodException -> L136
        if (r3 == null) goto L129;
        return (T) r3.invoke(null, new Object[]{r2, new String[0]});
    L129:
        throw new JSONException("Path deserialize erorr");     // Catch: InvocationTargetException -> L130 IllegalAccessException -> L133 NoSuchMethodException -> L136
    L122:
        if (method_paths_get_error == true) goto L124;
        method_paths_get = TypeUtils.loadClass("java.nio.file.Paths").getMethod("get", new Class[]{String.class, String[].class});     // Catch: InvocationTargetException -> L130 IllegalAccessException -> L133 NoSuchMethodException -> L136
    L138:
        throw new JSONException("MiscCodec not support " + r17);
    L140:
        throw new JSONException("MiscCodec not support " + r11.toString());
    L40:
        if ((r1 instanceof String) == false) goto L148;
        r2 = (String) r1;
        goto L42
    L148:
        if ((r1 instanceof JSONObject) == false) goto L166;
        JSONObject r4 = (JSONObject) r1;
        if (r11 != Currency.class) goto L160;
        String r18 = r4.getString("currency");
        if (r18 != null) goto L154;
        String r19 = r4.getString("currencyCode");
        if (r19 == null) goto L160;
        return (T) Currency.getInstance(r19);
    L154:
        return (T) Currency.getInstance(r18);
    L160:
        if (r11 != Map.Entry.class) goto L164;
        return (T) r4.entrySet().iterator().next();
    L164:
        return (T) r4.toJavaObject(r11);
    L166:
        throw new JSONException("expect string");
    L33:
        throw new JSONException("syntax error");
    L35:
        throw new JSONException("syntax error");
    L36:
        r1 = r10.parse();
        goto L37
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 4;
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public void write(JSONSerializer r5, Object r6, Object r7, Type r8, int r9) {
        SerializeWriter r10 = r5.out;
        if (r6 != null) goto L6;
        r10.writeNull();
        return;
    L6:
        Class<?> r11 = r6.getClass();
        if (r11 != SimpleDateFormat.class) goto L15;
        String r12 = ((SimpleDateFormat) r6).toPattern();
        if (r10.isEnabled(SerializerFeature.WriteClassName) == true) goto L11;
    L67:
        r10.writeString(r12);
        return;
    L11:
        if (r6.getClass() == r8) goto L67;
        r10.write(123);
        r10.writeFieldName(JSON.DEFAULT_TYPE_KEY);
        r5.write(r6.getClass().getName());
        r10.writeFieldValue(',', "val", r12);
        r10.write(125);
        return;
    L15:
        if (r11 != Class.class) goto L18;
        r12 = ((Class) r6).getName();
        goto L67
    L18:
        if (r11 != InetSocketAddress.class) goto L25;
        InetSocketAddress r13 = (InetSocketAddress) r6;
        InetAddress r14 = r13.getAddress();
        r10.write(123);
        if (r14 == null) goto L22;
        r10.writeFieldName("address");
        r5.write(r14);
        r10.write(44);
    L22:
        r10.writeFieldName("port");
        r10.writeInt(r13.getPort());
        r10.write(125);
        return;
    L25:
        if ((r6 instanceof File) == false) goto L28;
        r12 = ((File) r6).getPath();
        goto L67
    L28:
        if ((r6 instanceof InetAddress) == false) goto L31;
        r12 = ((InetAddress) r6).getHostAddress();
        goto L67
    L31:
        if ((r6 instanceof TimeZone) == false) goto L34;
        r12 = ((TimeZone) r6).getID();
        goto L67
    L34:
        if ((r6 instanceof Currency) == false) goto L37;
        r12 = ((Currency) r6).getCurrencyCode();
        goto L67
    L37:
        if ((r6 instanceof JSONStreamAware) == false) goto L41;
        ((JSONStreamAware) r6).writeJSONString(r10);
        return;
    L41:
        if ((r6 instanceof Iterator) == false) goto L45;
        writeIterator(r5, r10, (Iterator) r6);
        return;
    L45:
        if ((r6 instanceof Iterable) == false) goto L49;
        writeIterator(r5, r10, ((Iterable) r6).iterator());
        return;
    L49:
        if ((r6 instanceof Map.Entry) == false) goto L61;
        Map.Entry r15 = (Map.Entry) r6;
        Object r16 = r15.getKey();
        Object r17 = r15.getValue();
        if ((r16 instanceof String) == false) goto L56;
        String r18 = (String) r16;
        if ((r17 instanceof String) == false) goto L55;
        r10.writeFieldValueStringWithDoubleQuoteCheck('{', r18, (String) r17);
    L58:
        r10.write(125);
        return;
    L55:
        r10.write(123);
        r10.writeFieldName(r18);
    L57:
        r5.write(r17);
        goto L58
    L56:
        r10.write(123);
        r5.write(r16);
        r10.write(58);
        goto L57
    L61:
        if (r6.getClass().getName().equals("net.sf.json.JSONNull") == false) goto L65;
        r10.writeNull();
        return;
    L65:
        if ((r6 instanceof Node) == false) goto L70;
        r12 = toString((Node) r6);
        goto L67
    L70:
        throw new JSONException("not support class : " + r11);
    }

    protected void writeIterator(JSONSerializer r3, SerializeWriter r4, Iterator<?> r5) {
        r4.write(91);
        int r0 = 0;
    L4:
        if (r5.hasNext() == false) goto L8;
        if (r0 == 0) goto L7;
        r4.write(44);
    L7:
        r3.write(r5.next());
        r0 = r0 + 1;
        goto L4
    L8:
        r4.write(93);
    }
}
