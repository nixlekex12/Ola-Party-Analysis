package com.tp.vast;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.tp.ads.i;
import com.tp.ads.k;
import com.tp.ads.m;
import com.tp.ads.o;
import com.tp.adx.sdk.util.InnerLog;
import com.tp.adx.sdk.util.Preconditions;
import com.tp.adx.sdk.util.Streams;
import com.tp.adx.sdk.util.Strings;
import com.tp.adx.sdk.util.XmlUtils;
import com.tp.common.TPHttpUrlConnection;
import com.tradplus.ads.base.util.PrivacyDataInfo;
import java.io.BufferedInputStream;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: loaded from: classes4.dex */
public class VastXmlManagerAggregator extends AsyncTask<String, Void, VastVideoConfig> {
    public static final List<String> e = null;
    public final a a;
    public final double b;
    public final int c;
    public int d;

    public interface a {
        void onAggregationComplete(VastVideoConfig r1);
    }

    static {
        e = Arrays.asList(new String[]{"video/mp4", "video/3gpp"});
    }

    public VastXmlManagerAggregator(a r1, double r2, int r4, Context r5) {
        Preconditions.checkNotNull(r1);
        Preconditions.checkNotNull(r5);
        this.a = r1;
        this.b = r2;
        this.c = r4;
        r5.getApplicationContext();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29, types: [com.tp.vast.VastVideoConfig] */
    /* JADX WARN: Type inference failed for: r0v32, types: [com.tp.vast.VastVideoConfig] */
    /* JADX WARN: Type inference failed for: r0v61 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.tp.vast.VastXmlManagerAggregator] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.tp.vast.VastXmlManagerAggregator] */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.tp.vast.VastXmlManagerAggregator] */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.tp.vast.VastXmlManagerAggregator] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r26v0, types: [com.tp.vast.VastXmlManagerAggregator] */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [com.tp.vast.b, java.lang.Object] */
    public VastVideoConfig a(String r27, List<VastTracker> r28) {
        ?? r1 = this;
        List<VastTracker> r2 = r28;
        Preconditions.checkNotNull(r27, "vastXml cannot be null");
        Preconditions.checkNotNull(r2, "errorTrackers cannot be null");
        e r3 = new e();
        VastVideoConfig r4 = null;
        r3.a(r27);     // Catch: Exception -> L194
        ArrayList r0 = new ArrayList();
        Document r5 = r3.a;
        if (r5 == null) goto L12;
        NodeList r6 = r5.getElementsByTagName("Ad");
        int r7 = 0;
    L9:
        if (r7 >= r6.getLength()) goto L12;
        r0.add(new i(r6.item(r7)));
        r7 = r7 + 1;
    L12:
        if (r0.isEmpty() == false) goto L22;
        Document r8 = r3.a;
        if (r8 == null) goto L18;
        String r9 = XmlUtils.getFirstMatchingStringData(r8, "Error");
        if (TextUtils.isEmpty(r9) == true) goto L18;
        VastTracker r10 = new VastTracker.Builder(r9).build();
    L20:
        if (r10 == null) goto L22;
        boolean r11 = true;
    L23:
        if (r11 == false) goto L25;
        return null;
    L25:
        Iterator r12 = r0.iterator();
    L27:
        if (r12.hasNext() == false) goto L193;
        i r13 = (i) r12.next();
        String r14 = XmlUtils.getAttributeValue(r13.a, "sequence");
        if (TextUtils.isEmpty(r14) == false) goto L197;
    L36:
        boolean r15 = true;
    L37:
        if (r15 == false) goto L27;
        Node r16 = XmlUtils.getFirstMatchingChildNode(r13.a, "InLine");
        if (r16 == null) goto L42;
        ?? r17 = new k(r16);
    L43:
        if (r17 == 0) goto L130;
        Preconditions.checkNotNull(r17);
        Preconditions.checkNotNull(r28);
        Iterator r18 = ((ArrayList) r17.d()).iterator();
        VastXmlManagerAggregator this = r1;
    L46:
        if (r18.hasNext() == false) goto L124;
        d r19 = (d) r18.next();
        Rect r110 = new Rect();
        r19.getClass();
        ArrayList r111 = new ArrayList();
        Node r112 = XmlUtils.getFirstMatchingChildNode(r19.a, "MediaFiles");
        if (r112 == null) goto L54;
        Iterator<Node> r113 = XmlUtils.getMatchingChildNodes(r112, "MediaFile").iterator();
    L52:
        if (r113.hasNext() == false) goto L54;
        r111.add(new m(r113.next()));
    L54:
        Preconditions.checkNotNull(r111, "managers cannot be null");
        ArrayList r20 = new ArrayList(r111);
        double r114 = Double.NEGATIVE_INFINITY;
        Iterator r21 = r20.iterator();
        ?? r115 = r4;
    L56:
        if (r21.hasNext() == false) goto L116;
        m r22 = (m) r21.next();
        String r23 = XmlUtils.getAttributeValue(r22.a, "type");
        String r116 = XmlUtils.getNodeValue(r22.a);
        r12 = r12;
        if (e.contains(r23) == false) goto L114;
        if (r116 == null) goto L114;
        Iterator r117 = r18;
        Integer r24 = XmlUtils.getAttributeValueAsInt(r22.a, "width");
        Integer r25 = XmlUtils.getAttributeValueAsInt(r22.a, "height");
        i r26 = r13;
        Integer r29 = XmlUtils.getAttributeValueAsInt(r22.a, "bitrate");
        if (r29 != null) goto L72;
        r29 = XmlUtils.getAttributeValueAsInt(r22.a, "minBitrate");
        Integer r30 = XmlUtils.getAttributeValueAsInt(r22.a, "maxBitrate");
        if (r29 == null) goto L69;
        if (r30 == null) goto L69;
        r29 = Integer.valueOf((r30.intValue() + r29.intValue()) / 2);
    L69:
        if (r29 != null) goto L72;
        r29 = r30;
    L72:
        if (r24 == null) goto L112;
        if (r24.intValue() <= 0) goto L112;
        if (r25 == null) goto L112;
        if (r25.intValue() <= 0) goto L112;
        int r31 = r24.intValue();
        e r210 = r3;
        d r211 = r19;
        double r32 = Math.abs(this.b - (((double) r31) / ((double) r25.intValue())));
        int r118 = this.c;
        double r33 = r32 + ((double) Math.abs((r118 - r31) / r118));
        if (r29 != null) goto L82;
    L85:
        int r34 = 0;
    L87:
        if (700 <= r34) goto L89;
    L91:
        double r119 = Math.min(Math.abs(700 - r34) / 700.0f, Math.abs(1500 - r34) / 1500.0f);
    L92:
        if (r23 != null) goto L94;
        r23 = "";
    L94:
        byte r35 = -1;
        int r36 = r23.hashCode();
        if (r36 == (-1664118616)) goto L103;
        if (r36 != 1331848029) goto L106;
        if (r23.equals("video/mp4") == false) goto L106;
        r35 = 0;
    L106:
        if (r35 == 0) goto L108;
        double r37 = 1.0d;
    L109:
        double r38 = r37 * (1.0d / ((r33 + 1.0d) + r119));
        if (r38 > r114) goto L111;
    L115:
        r18 = r117;
        r13 = r26;
        r3 = r210;
        r19 = r211;
        goto L56
    L111:
        r110.set(0, 0, r24.intValue(), r25.intValue());
        r114 = r38;
        r18 = r117;
        r115 = r116;
        r13 = r26;
        r3 = r210;
        r19 = r211;
        goto L56
    L108:
        r37 = 1.5d;
        goto L109
    L103:
        if (r23.equals("video/3gpp") == false) goto L106;
        r35 = 1;
        goto L106
    L89:
        if (r34 > 1500) goto L91;
        r119 = 0.0d;
        goto L92
    L82:
        if (r29.intValue() < 0) goto L85;
        r34 = r29.intValue();
    L112:
        r210 = r3;
        r211 = r19;
    L114:
        r26 = r13;
        r210 = r3;
        r117 = r18;
        r211 = r19;
        r21.remove();
        goto L115
    L116:
        i r212 = r13;
        e r213 = r3;
        Iterator r120 = r12;
        Iterator r121 = r18;
        d r214 = r19;
        if (r115 != 0) goto L118;
        this = this;
        r2 = r28;
        r12 = r120;
        r18 = r121;
        r13 = r212;
        r3 = r213;
        r4 = null;
        goto L46
    L118:
        ?? r39 = new VastVideoConfig();
        r39.addImpressionTrackers(r17.c());
        ?? r40 = this;
        r40.a(r214, r39);
        Node r41 = XmlUtils.getFirstMatchingChildNode(r214.a, "VideoClicks");
        if (r41 != null) goto L121;
        String r42 = null;
    L122:
        r39.setClickThroughUrl(r42);
        r39.setNetworkMediaFileUrl(r115);
        r39.setVideoWidth(r110.width());
        r39.setVideoHeight(r110.height());
        r39.addVastCompanionAdConfigs(r40.a(r17.a()));
        List<VastTracker> r43 = r28;
        r43.addAll(r17.b());
        r39.addErrorTrackers(r43);
        r40.a(r17, r39);
        r40.b(r17, r39);
        r40.a(r17.a, r39);
        ?? r44 = r39;
        ?? r45 = r40;
    L125:
        e r46 = r213;
        if (r44 != 0) goto L127;
        r13 = r212;
        r1 = r45;
    L131:
        Node r47 = XmlUtils.getFirstMatchingChildNode(r13.a, "Wrapper");
        if (r47 == null) goto L134;
        o r48 = new o(r47);
    L135:
        if (r48 == null) goto L191;
        ArrayList r49 = new ArrayList(r43);
        r49.addAll(r48.b());
        String r50 = XmlUtils.getNodeValue(XmlUtils.getFirstMatchingChildNode(r48.a, "VASTAdTagURI"));
        if (r50 != null) goto L201;
    L157:
        String r51 = null;
    L160:
        if (r51 == null) goto L191;
        VastVideoConfig r52 = r1.a(r51, r49);
        if (r52 == null) goto L191;
        r52.addImpressionTrackers(r48.c());
        Iterator r53 = ((ArrayList) r48.d()).iterator();
    L167:
        if (r53.hasNext() == false) goto L169;
        r1.a((d) r53.next(), r52);
        goto L167
    L169:
        r1.a(r48, r52);
        r1.b(r48, r52);
        r1.a(r48.a, r52);
        List<c> r54 = r48.a();
        if (r52.hasCompanionAd() == true) goto L172;
        r52.addVastCompanionAdConfigs(r1.a(r54));
    L189:
        r1.a(r46, r52);
        return r52;
    L172:
        Iterator<VastCompanionAdConfig> r55 = r52.getVastCompanionAdConfigs().iterator();
    L174:
        if (r55.hasNext() == false) goto L189;
        VastCompanionAdConfig r56 = r55.next();
        Iterator r57 = ((ArrayList) r54).iterator();
    L177:
        if (r57.hasNext() == false) goto L174;
        c r58 = (c) r57.next();
        if (TextUtils.isEmpty(XmlUtils.getNodeValue(XmlUtils.getFirstMatchingChildNode(r58.b.a, "StaticResource"))) == true) goto L181;
    L186:
        boolean r59 = true;
    L187:
        if (r59 == true) goto L177;
        r56.addClickTrackers(r58.a());
        r56.addCreativeViewTrackers(r58.b());
        goto L177
    L181:
        if (TextUtils.isEmpty(XmlUtils.getNodeValue(XmlUtils.getFirstMatchingChildNode(r58.b.a, "HTMLResource"))) == false) goto L186;
        if (TextUtils.isEmpty(XmlUtils.getNodeValue(XmlUtils.getFirstMatchingChildNode(r58.b.a, "IFrameResource"))) == false) goto L186;
        r59 = false;
        goto L187
    L201:
        Preconditions.checkNotNull(r50);     // Catch: Exception -> L158
        int r60 = r1.d;     // Catch: Exception -> L158
        if (r60 >= 10) goto L157;
        r1.d = r60 + 1;     // Catch: Exception -> L158
        HttpURLConnection r61 = TPHttpUrlConnection.getHttpUrlConnection(r50);     // Catch: Throwable -> L150
        BufferedInputStream r62 = new BufferedInputStream(r61.getInputStream());     // Catch: Throwable -> L148
        r51 = Strings.fromStream(r62);     // Catch: Throwable -> L146
        Streams.closeStream(r62);     // Catch: Exception -> L158
        r61.disconnect();     // Catch: Exception -> L158
    L146:
        th = th;
    L153:
        Streams.closeStream(r62);     // Catch: Exception -> L158
        if (r61 == null) goto L156;
        r61.disconnect();     // Catch: Exception -> L158
    L156:
        throw th;     // Catch: Exception -> L158
    L148:
        th = th;
    L152:
        r62 = null;
    L150:
        th = th;
        r61 = null;
    L158:
        e = move-exception;
        InnerLog.v("Failed to follow VAST redirect" + e);
        r49.isEmpty();
    L191:
        r12 = r120;
        r4 = null;
        List<VastTracker> r215 = r43;
        r3 = r46;
        r2 = r215;
        goto L27
    L134:
        r48 = null;
        goto L135
    L127:
        r45.a(r46, r44);
        return r44;
    L121:
        r42 = XmlUtils.getNodeValue(XmlUtils.getFirstMatchingChildNode(r41, "ClickThrough"));
        goto L122
    L124:
        r212 = r13;
        r213 = r3;
        r120 = r12;
        r43 = r2;
        r44 = 0;
        r45 = this;
        goto L125
    L130:
        r120 = r12;
        e r216 = r3;
        r43 = r2;
        r46 = r216;
        r1 = r1;
        goto L131
    L42:
        r17 = r4;
        goto L43
    L197:
        if (Integer.parseInt(r14) < 2) goto L36;
        r15 = false;
        goto L37
    L193:
        return r4;
    L18:
        r10 = null;
    L22:
        r11 = false;
    L194:
        e = move-exception;
        InnerLog.v("Failed to parse VAST XML" + e);
        return null;
    }

    public Set<VastCompanionAdConfig> a(List<c> r21) {
        Preconditions.checkNotNull(r21, "managers cannot be null");
        HashSet r1 = new HashSet();
        ArrayList r2 = new ArrayList(r21);
        VastResource.Type[] r0 = VastResource.Type.values();
        int r3 = r0.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L20;
        VastResource.Type r5 = r0[r4];
        Iterator r6 = r2.iterator();
    L6:
        if (r6.hasNext() == false) goto L19;
        c r7 = (c) r6.next();
        Integer r8 = XmlUtils.getAttributeValueAsInt(r7.a, "width");
        Integer r9 = XmlUtils.getAttributeValueAsInt(r7.a, "height");
        if (r8 == null) goto L6;
        if (r8.intValue() < 300) goto L6;
        if (r9 == null) goto L6;
        if (r9.intValue() < 250) goto L6;
        Point r10 = new Point(r8.intValue(), r9.intValue());
        VastResource r15 = VastResource.fromVastResourceXmlManager(r7.b, r5, r10.x, r10.y);
        if (r15 == null) goto L6;
        r1.add(new VastCompanionAdConfig(r10.x, r10.y, r15, XmlUtils.getNodeValue(XmlUtils.getFirstMatchingChildNode(r7.a, "CompanionClickThrough")), r7.a(), r7.b(), null));
        goto L6
    L19:
        r4 = r4 + 1;
        goto L3
    L20:
        return r1;
    }

    public final void a(b r8, VastVideoConfig r9) {
        Preconditions.checkNotNull(r8);
        Preconditions.checkNotNull(r9);
        if (r9.getVideoViewabilityTracker() == null) goto L5;
        return;
    L5:
        Node r10 = XmlUtils.getFirstMatchingChildNode(r8.a, "Extensions");
        VideoViewabilityTracker r0 = null;
        if (r10 != null) goto L8;
        VastExtensionParentXmlManager r1 = null;
    L9:
        if (r1 == null) goto L64;
        Iterator r11 = ((ArrayList) r1.a()).iterator();
    L12:
        if (r11.hasNext() == false) goto L65;
        VastExtensionXmlManager r2 = (VastExtensionXmlManager) r11.next();
        if ("MoPub".equals(XmlUtils.getAttributeValue(r2.a, "type")) == false) goto L12;
        Node r12 = XmlUtils.getFirstMatchingChildNode(r2.a, "MoPubViewabilityTracker");
        if (r12 == null) goto L53;
        VideoViewabilityTrackerXmlManager r3 = new VideoViewabilityTrackerXmlManager(r12);
        String r13 = XmlUtils.getAttributeValue(r3.a, "viewablePlaytime");
        if (r13 == null) goto L33;
        VastAbsoluteProgressTracker.Companion r4 = VastAbsoluteProgressTracker.Companion;
        if (r4.isAbsoluteTracker(r13) == false) goto L59;
        Integer r14 = r4.parseAbsoluteOffset(r13);     // Catch: NumberFormatException -> L25
    L30:
        if (r14 == null) goto L33;
        if (r14.intValue() < 0) goto L33;
    L34:
        String r5 = XmlUtils.getAttributeValue(r3.a, "percentViewable");
        if (r5 != null) goto L57;
    L45:
        Integer r6 = null;
    L46:
        String r7 = XmlUtils.getNodeValue(r3.a);
        if (r14 == null) goto L53;
        if (r6 == null) goto L53;
        if (TextUtils.isEmpty(r7) == true) goto L53;
        r0 = new VideoViewabilityTracker.Builder(r7, r14.intValue(), r6.intValue()).build();
        goto L53
    L57:
        r6 = Integer.valueOf((int) Float.parseFloat(r5.replace("%", "")));     // Catch: NumberFormatException -> L39
    L40:
        if (r6 == null) goto L45;
        if (r6.intValue() < 0) goto L45;
        if (r6.intValue() <= 100) goto L46;
    L39:
        InnerLog.v(String.format("Invalid VAST percentViewable format for \"d{1,3}%%\": %s:", new Object[]{r5}));
        r6 = null;
    L25:
        String r15 = String.format("Invalid VAST viewablePlaytime format for \"HH:MM:SS[.mmm]\": %s:", new Object[]{r13});
    L29:
        InnerLog.v(r15);
        r14 = null;
        goto L30
    L59:
        r14 = Integer.valueOf((int) (Float.parseFloat(r13) * 1000.0f));     // Catch: NumberFormatException -> L28
    L28:
        r15 = String.format("Invalid VAST viewablePlaytime format for \"SS[.mmm]\": %s:", new Object[]{r13});
    L33:
        r14 = null;
    L53:
        r9.setVideoViewabilityTracker(r0);
        return;
    L65:
        return;
    L64:
        return;
    L8:
        r1 = new VastExtensionParentXmlManager(r10);
        goto L9
    }

    public final void a(d r27, VastVideoConfig r28) {
        Preconditions.checkNotNull(r27, "linearXmlManager cannot be null");
        Preconditions.checkNotNull(r28, "vastVideoConfig cannot be null");
        r27.getClass();
        ArrayList r2 = new ArrayList();
        Iterator r3 = ((ArrayList) r27.a("start")).iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r2.add(new VastAbsoluteProgressTracker.Builder((String) r3.next(), 0).build());
        goto L4
    L6:
        Node r4 = XmlUtils.getFirstMatchingChildNode(r27.a, "TrackingEvents");
        if (r4 == null) goto L31;
        Iterator<Node> r12 = XmlUtils.getMatchingChildNodes(r4, "Tracking", "event", Collections.singletonList("progress")).iterator();
    L10:
        if (r12.hasNext() == false) goto L25;
        Node r13 = r12.next();
        String r14 = XmlUtils.getAttributeValue(r13, "offset");
        if (r14 == null) goto L10;
        String r15 = r14.trim();
        VastAbsoluteProgressTracker.Companion r16 = VastAbsoluteProgressTracker.Companion;
        if (r16.isAbsoluteTracker(r15) == false) goto L10;
        String r17 = XmlUtils.getNodeValue(r13);
        Integer r18 = r16.parseAbsoluteOffset(r15);     // Catch: NumberFormatException -> L23
        if (r18 == null) goto L10;
        if (r18.intValue() < 0) goto L10;
        r2.add(new VastAbsoluteProgressTracker.Builder(r17, r18.intValue()).build());     // Catch: NumberFormatException -> L23
    L23:
        InnerLog.v(String.format("Failed to parse VAST progress tracker %s", new Object[]{r15}));
        goto L10
    L25:
        Iterator<Node> r5 = XmlUtils.getMatchingChildNodes(r4, "Tracking", "event", Collections.singletonList("creativeView")).iterator();
    L27:
        if (r5.hasNext() == false) goto L31;
        String r6 = XmlUtils.getNodeValue(r5.next());
        if (r6 == null) goto L27;
        r2.add(new VastAbsoluteProgressTracker.Builder(r6, 0).build());
    L31:
        Collections.sort(r2);
        r28.addAbsoluteTrackers(r2);
        ArrayList r7 = new ArrayList();
        r27.a(r7, r27.a("firstQuartile"), 0.25f);
        r27.a(r7, r27.a("midpoint"), 0.5f);
        r27.a(r7, r27.a("thirdQuartile"), 0.75f);
        Node r8 = XmlUtils.getFirstMatchingChildNode(r27.a, "TrackingEvents");
        if (r8 == null) goto L47;
        Iterator<Node> r9 = XmlUtils.getMatchingChildNodes(r8, "Tracking", "event", Collections.singletonList("progress")).iterator();
    L35:
        if (r9.hasNext() == false) goto L47;
        Node r10 = r9.next();
        String r11 = XmlUtils.getAttributeValue(r10, "offset");
        if (r11 == null) goto L35;
        String r19 = r11.trim();
        if (VastFractionalProgressTracker.Companion.isPercentageTracker(r19) == false) goto L35;
        String r20 = XmlUtils.getNodeValue(r10);
        float r21 = Float.parseFloat(r19.replace("%", "")) / 100.0f;     // Catch: NumberFormatException -> L46
        if (r21 < 0.0f) goto L35;
        r7.add(new VastFractionalProgressTracker.Builder(r20, r21).build());     // Catch: NumberFormatException -> L46
    L46:
        InnerLog.v(String.format("Failed to parse VAST progress tracker %s", new Object[]{r19}));
    L47:
        Collections.sort(r7);
        r28.addFractionalTrackers(r7);
        List<String> r22 = r27.a("pause");
        ArrayList r23 = new ArrayList();
        Iterator r24 = ((ArrayList) r22).iterator();
    L49:
        if (r24.hasNext() == false) goto L51;
        r23.add(new VastTracker.Builder((String) r24.next()).isRepeatable(true).build());
        goto L49
    L51:
        r28.addPauseTrackers(r23);
        List<String> r25 = r27.a("resume");
        ArrayList r26 = new ArrayList();
        Iterator r29 = ((ArrayList) r25).iterator();
    L53:
        if (r29.hasNext() == false) goto L55;
        r26.add(new VastTracker.Builder((String) r29.next()).isRepeatable(true).build());
        goto L53
    L55:
        r28.addResumeTrackers(r26);
        r28.addCompleteTrackers(r27.b("complete"));
        List<? extends VastTracker> r30 = r27.b("close");
        ((ArrayList) r30).addAll(r27.b("closeLinear"));
        r28.addCloseTrackers(r30);
        r28.addSkipTrackers(r27.b("skip"));
        ArrayList r31 = new ArrayList();
        Node r32 = XmlUtils.getFirstMatchingChildNode(r27.a, "VideoClicks");
        if (r32 == null) goto L64;
        Iterator<Node> r33 = XmlUtils.getMatchingChildNodes(r32, "ClickTracking").iterator();
    L60:
        if (r33.hasNext() == false) goto L64;
        String r34 = XmlUtils.getNodeValue(r33.next());
        if (r34 == null) goto L60;
        r31.add(new VastTracker.Builder(r34).build());
    L64:
        r28.addClickTrackers(r31);
        VastIconConfig r35 = null;
        String r36 = null;
        if (r28.getSkipOffset() != null) goto L75;
        String r37 = XmlUtils.getAttributeValue(r27.a, "skipoffset");
        if (r37 != null) goto L70;
    L71:
        String r38 = null;
    L73:
        r28.setSkipOffset(r38);
        goto L75
    L70:
        if (r37.trim().isEmpty() == true) goto L71;
        r38 = r37.trim();
    L75:
        if (r28.getVastIconConfig() != null) goto L204;
        ArrayList r39 = new ArrayList();
        Node r0 = XmlUtils.getFirstMatchingChildNode(r27.a, "Icons");
        if (r0 == null) goto L83;
        Iterator<Node> r1 = XmlUtils.getMatchingChildNodes(r0, "Icon").iterator();
    L81:
        if (r1.hasNext() == false) goto L83;
        r39.add(new VastIconXmlManager(r1.next()));
    L83:
        Preconditions.checkNotNull(r39, "managers cannot be null");
        ArrayList r40 = new ArrayList(r39);
        VastResource.Type[] r41 = VastResource.Type.values();
        int r42 = r41.length;
        int r110 = 0;
    L84:
        if (r110 >= r42) goto L132;
        VastResource.Type r43 = r41[r110];
        Iterator r44 = r40.iterator();
    L87:
        if (r44.hasNext() == false) goto L131;
        VastIconXmlManager r45 = (VastIconXmlManager) r44.next();
        Integer r46 = XmlUtils.getAttributeValueAsInt(r45.a, "width");
        Integer r111 = XmlUtils.getAttributeValueAsInt(r45.a, "height");
        if (r46 == null) goto L87;
        if (r46.intValue() <= 0) goto L87;
        if (r46.intValue() > 300) goto L87;
        if (r111 == null) goto L87;
        if (r111.intValue() <= 0) goto L87;
        if (r111.intValue() > 300) goto L87;
        VastResource r210 = VastResource.fromVastResourceXmlManager(r45.b, r43, r46.intValue(), r111.intValue());
        if (r210 == null) goto L87;
        int r112 = XmlUtils.getAttributeValueAsInt(r45.a, "width").intValue();
        int r113 = XmlUtils.getAttributeValueAsInt(r45.a, "height").intValue();
        String r47 = XmlUtils.getAttributeValue(r45.a, "offset");
        Integer r211 = VastAbsoluteProgressTracker.Companion.parseAbsoluteOffset(r47);     // Catch: NumberFormatException -> L106
    L107:
        String r48 = XmlUtils.getAttributeValue(r45.a, "duration");
        Integer r212 = VastAbsoluteProgressTracker.Companion.parseAbsoluteOffset(r48);     // Catch: NumberFormatException -> L110
    L111:
        Node r49 = XmlUtils.getFirstMatchingChildNode(r45.a, "IconClicks");
        ArrayList r50 = new ArrayList();
        if (r49 == null) goto L120;
        Iterator<Node> r51 = XmlUtils.getMatchingChildNodes(r49, "IconClickTracking").iterator();
    L116:
        if (r51.hasNext() == false) goto L120;
        String r52 = XmlUtils.getNodeValue(r51.next());
        if (r52 == null) goto L116;
        r50.add(new VastTracker.Builder(r52).build());
    L120:
        Node r53 = XmlUtils.getFirstMatchingChildNode(r45.a, "IconClicks");
        if (r53 == null) goto L124;
        r36 = XmlUtils.getNodeValue(XmlUtils.getFirstMatchingChildNode(r53, "IconClickThrough"));
    L124:
        String r213 = r36;
        List<Node> r54 = XmlUtils.getMatchingChildNodes(r45.a, "IconViewTracking");
        ArrayList r55 = new ArrayList();
        Iterator<Node> r56 = r54.iterator();
    L126:
        if (r56.hasNext() == false) goto L130;
        String r57 = XmlUtils.getNodeValue(r56.next());
        if (r57 == null) goto L126;
        r55.add(new VastTracker.Builder(r57).build());
        goto L126
    L130:
        r35 = new VastIconConfig(r112, r113, r211, r212, r210, r50, r213, r55);
    L110:
        InnerLog.v(String.format("Invalid VAST icon duration format: %s:" + r48, new Object[0]));
        r212 = null;
    L106:
        InnerLog.v(String.format("Invalid VAST icon offset format: %s:" + r47, new Object[0]));
        r211 = null;
        goto L107
    L131:
        r110 = r110 + 1;
    L132:
        r28.setVastIconConfig(r35);
        return;
    }

    public final void a(e r5, VastVideoConfig r6) {
        Preconditions.checkNotNull(r5, "xmlManager cannot be null");
        Preconditions.checkNotNull(r6, "vastVideoConfig cannot be null");
        List<String> r0 = XmlUtils.getStringDataAsList(r5.a, "MP_TRACKING_URL");
        ArrayList r1 = new ArrayList(r0.size());
        Iterator<String> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        r1.add(new VastTracker.Builder(r2.next()).build());
        goto L4
    L6:
        r6.addImpressionTrackers(r1);
        String r3 = null;
        if (r6.getCustomCtaText() != null) goto L16;
        String r4 = XmlUtils.getFirstMatchingStringData(r5.a, "MoPubCtaText");
        if (r4 != null) goto L11;
    L13:
        r4 = null;
    L14:
        r6.setCustomCtaText(r4);
        goto L16
    L11:
        if (r4.length() > 15) goto L13;
    L16:
        if (r6.getCustomSkipText() != null) goto L24;
        String r7 = XmlUtils.getFirstMatchingStringData(r5.a, "MoPubSkipText");
        if (r7 != null) goto L20;
    L22:
        r6.setCustomSkipText(r3);
        goto L24
    L20:
        if (r7.length() > 8) goto L22;
        r3 = r7;
    L24:
        if (r6.getCustomCloseIconUrl() != null) goto L28;
        r6.setCustomCloseIconUrl(XmlUtils.getFirstMatchingStringData(r5.a, "MoPubCloseIcon"));
        return;
    }

    public final void a(Node r2, VastVideoConfig r3) {
        r3.addViewabilityVendors(new com.tp.vast.a(r2).a);
    }

    public final void b(b r2, VastVideoConfig r3) {
        Node r4 = XmlUtils.getFirstMatchingChildNode(r2.a, "Extensions");
        if (r4 != null) goto L5;
        VastExtensionParentXmlManager r5 = null;
    L6:
        if (r5 == null) goto L13;
        Iterator r6 = ((ArrayList) r5.a()).iterator();
    L9:
        if (r6.hasNext() == false) goto L19;
        VastExtensionXmlManager r0 = (VastExtensionXmlManager) r6.next();
        if (r0 == null) goto L9;
        a(r0.a, r3);
        goto L9
    L19:
        return;
    L13:
        return;
    L5:
        r5 = new VastExtensionParentXmlManager(r4);
        goto L6
    }

    /* JADX INFO: renamed from: doInBackground, reason: avoid collision after fix types in other method */
    public VastVideoConfig doInBackground2(String... r4) {
        if (r4 != null) goto L5;
    L13:
        return null;
    L5:
        if (r4.length == 0) goto L13;
        String r5 = r4[0];
        if (r5 == null) goto L13;
        return a(r5, new ArrayList());
    L11:
        e = move-exception;
        InnerLog.v("Unable to generate VastVideoConfig." + e);
        goto L13
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ VastVideoConfig doInBackground(String[] r1) {
        return doInBackground2(r1);
    }

    @Override // android.os.AsyncTask
    public void onCancelled() {
        a r0 = this.a;
        if (r0 == null) goto L5;
        r0.onAggregationComplete(null);
        return;
    L5:
        InnerLog.v("onCancelled listener is null");
    }

    /* JADX INFO: renamed from: onPostExecute, reason: avoid collision after fix types in other method */
    public void onPostExecute2(VastVideoConfig r2) {
        a r0 = this.a;
        if (r0 == null) goto L5;
        r0.onAggregationComplete(r2);
        return;
    L5:
        InnerLog.v("onPostExecute listener is null");
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onPostExecute(VastVideoConfig r1) {
        onPostExecute2(r1);
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        HashMap<String, Boolean> r0 = PrivacyDataInfo.getInstance().getPrivacyDeviceParam();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.containsKey("ua") == true) goto L9;
        System.getProperty("http.agent");
        return;
    }
}
