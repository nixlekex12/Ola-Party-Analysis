package tv.athena.live.component.business.utils;

import com.yy.liveplatform.proto.nano.LpfConfig;
import com.yy.liveplatform.proto.nano.LpfLiveinfo;
import com.yy.liveplatform.proto.nano.LpfLiveroomtemplateV2;
import com.yy.transvod.player.VodPlayer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.j;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.wath.AudienceCDNStatus;
import tv.athena.live.api.wath.MediaProtocol;
import tv.athena.live.api.wath.MediaType;
import tv.athena.live.api.wath.bean.LineStreamInfo;
import tv.athena.live.basesdk.config.BaseDataConfig;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class a {
    public static final a a = null;

    /* JADX INFO: renamed from: tv.athena.live.component.business.utils.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2863a<T> implements Comparator<T> {
        final /* synthetic */ Map a;

        public C2863a(Map r1) {
            this.a = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r5, T r6) {
            LpfLiveroomtemplateV2.AudienceLineStreamInfo r7 = (LpfLiveroomtemplateV2.AudienceLineStreamInfo) r5;
            Set r0 = this.a.keySet();
            Integer r1 = null;
            if (r0 == null) goto L5;
            Integer r8 = Integer.valueOf(r.l0(r0, r7.lineId + r7.serviceProvider));
        L6:
            Integer r9 = Integer.valueOf(r8.intValue());
            LpfLiveroomtemplateV2.AudienceLineStreamInfo r10 = (LpfLiveroomtemplateV2.AudienceLineStreamInfo) r6;
            Set r2 = this.a.keySet();
            if (r2 == null) goto L10;
            r1 = Integer.valueOf(r.l0(r2, r10.lineId + r10.serviceProvider));
        L10:
            return kotlin.comparisons.a.d(r9, Integer.valueOf(r1.intValue()));
        L5:
            r8 = null;
            goto L6
        }
    }

    static {
        a = new a();
    }

    private a() {
    }

    @Nullable
    public final LinkedList<LineStreamInfo> a(@NotNull LpfLiveroomtemplateV2.LiveRoomInfoV2 r37, @NotNull Function1<? super AudienceCDNStatus, Unit> r38) {
        LpfLiveroomtemplateV2.LiveRoomInfoV2 r0 = r37;
        Intrinsics.g(r0, "roomInfoV2");
        Intrinsics.g(r38, "notifyAudienceCDNStatus");
        LpfLiveroomtemplateV2.AudienceLineStreamInfo[] r2 = r0.audienceLineStreamInfos;
        LinkedList<LineStreamInfo> r3 = new LinkedList();
        LinkedHashMap r4 = new LinkedHashMap();
        LinkedHashMap r5 = new LinkedHashMap();
        LpfConfig.AudienceStreamStrategy r6 = BaseDataConfig.E();
        if (r6 == null) goto L16;
        LpfConfig.AudienceStreamStrategy.SelectionStrategy[] r7 = r6.selectionStrategies;
        if (r7 == null) goto L16;
        if (r7.length != 0) goto L9;
        boolean r10 = true;
    L11:
        if ((!r10) == false) goto L15;
        int r11 = r7.length;
        int r12 = 0;
    L13:
        if (r12 >= r11) goto L15;
        LpfConfig.AudienceStreamStrategy.SelectionStrategy r13 = r7[r12];
        String r14 = r13.streamLineId + r13.serviceProvider;
        String r15 = r13.streamLineId + r13.serviceProvider;
        r5.put(r15, Boolean.valueOf(r13.isSupportQuic));
        int[] r16 = r13.mediaProtocols;
        Intrinsics.d(r16, "it.mediaProtocols");
        r4.put(r14, r16);
        tv.athena.live.utils.a.f("VideoUtils", "selectionStrategies [strategyKey: " + r14 + " ] - [value : " + r13.mediaProtocols + "],[key: " + r15 + " ] - [value : " + r13.isSupportQuic + ']');
        r12 = r12 + 1;
    L15:
        Unit r8 = Unit.a;
        goto L16
    L9:
        r10 = false;
    L16:
        List r9 = null;
        if (r4.isEmpty() == false) goto L20;
        tv.athena.live.utils.a.f("VideoUtils", "handleRoomInfoV2 selectionStrategies == null");
        r38.invoke(AudienceCDNStatus.END);
        return null;
    L20:
        Intrinsics.d(r2, "audienceStreamInfos");
        ArrayList r17 = new ArrayList();
        int r18 = r2.length;
        int r19 = 0;
    L21:
        if (r19 >= r18) goto L26;
        LpfLiveroomtemplateV2.AudienceLineStreamInfo r110 = r2[r19];
        if (r4.containsKey(r110.lineId + r110.serviceProvider) == false) goto L25;
        r17.add(r110);
    L25:
        r19 = r19 + 1;
        goto L21
    L26:
        List r20 = r.J0(r17, new C2863a(r4));
        if (r20.isEmpty() == true) goto L29;
    L31:
        Unit r1 = Unit.a;
        Iterator r21 = r20.iterator();
    L33:
        if (r21.hasNext() == false) goto L96;
        LpfLiveroomtemplateV2.AudienceLineStreamInfo r22 = (LpfLiveroomtemplateV2.AudienceLineStreamInfo) r21.next();
        int r23 = r22.serviceProvider;
        String r24 = r22.lineId;
        int[] r111 = (int[]) r4.get(r24 + r23);
        if (r111 == null) goto L37;
        List r112 = j.f0(r111);
    L38:
        Boolean r25 = (Boolean) r5.get(r24 + r23);
        if (r25 == null) goto L41;
        boolean r26 = r25.booleanValue();
    L42:
        Unit r113 = Unit.a;
        LpfLiveroomtemplateV2.AudienceStreamInfo[] r27 = r22.audienceStreamInfos;
        Intrinsics.d(r27, "audienceLineStreamInfo.audienceStreamInfos");
        int r114 = r27.length;
        int r115 = 0;
    L43:
        if (r115 >= r114) goto L94;
        LpfLiveroomtemplateV2.AudienceStreamInfo r116 = r27[r115];
        long[] r117 = r116.joinStreamUids;
        Intrinsics.d(r117, "audienceStreamInfo.joinStreamUids");
        List r28 = j.g0(r117);
        LpfLiveinfo.ChannelLiveInfo r118 = r0.channelInfo;
        if (r118 == null) goto L47;
        String r119 = r118.streamRoomId;
    L48:
        LpfLiveroomtemplateV2.CommonSteamInfo[] r120 = r116.streamInfosIncludeH265;
        Intrinsics.d(r120, "audienceStreamInfo.streamInfosIncludeH265");
        ArrayList r121 = new ArrayList();
        int r29 = r120.length;
        int r30 = 0;
    L49:
        Iterator r39 = r21;
        if (r30 >= r29) goto L61;
        LpfLiveroomtemplateV2.CommonSteamInfo r31 = r120[r30];
        LpfLiveroomtemplateV2.AudienceStreamInfo[] r34 = r27;
        int r32 = r31.mediaProtocol;
        if (r112 == null) goto L56;
        LinkedHashMap r35 = r4;
        if (r112.contains(Integer.valueOf(r32)) != true) goto L57;
        boolean r33 = true;
    L58:
        if (r33 == false) goto L60;
        r121.add(r31);
    L60:
        r30 = r30 + 1;
        r21 = r39;
        r27 = r34;
        r4 = r35;
    L57:
        r33 = false;
        goto L58
    L56:
        r35 = r4;
        goto L57
    L61:
        LpfLiveroomtemplateV2.AudienceStreamInfo[] r36 = r27;
        LinkedHashMap r310 = r4;
        Iterator r40 = r121.iterator();
    L63:
        if (r40.hasNext() == false) goto L93;
        LpfLiveroomtemplateV2.CommonSteamInfo r41 = (LpfLiveroomtemplateV2.CommonSteamInfo) r40.next();
        String[] r42 = r41.streamUrls;
        Intrinsics.d(r42, "it.streamUrls");
        List r210 = j.h0(r42);
        String r43 = r41.streamDefinition;
        int r44 = r41.mediaProtocol;
        if (r44 != 0) goto L67;
    L78:
        MediaProtocol r45 = MediaProtocol.THUNDER_BOLOT;
    L79:
        MediaProtocol r211 = r45;
        int r46 = r41.mediaType;
        if (r46 == 0) goto L91;
        if (r46 != 1) goto L84;
        MediaType r47 = MediaType.MT_AUDIO;
    L92:
        Intrinsics.d(r43, "streamDefinition");
        r3.add(new LineStreamInfo(r23, r119, r28, r47, r211, r210, r43, r41.videoWidth, r41.videoHeight, r41.videoBitrate, r41.videoFrameRate, null, r26, r41.configResolution, r41.videoCodec, 2048, null));
        goto L63
    L84:
        if (r46 == 2) goto L88;
        if (r46 != 3) goto L91;
        r47 = MediaType.NONE;
        goto L92
    L88:
        r47 = MediaType.MT_VIDEO;
    L91:
        r47 = MediaType.MT_AV;
        goto L92
    L67:
        if (r44 != 1) goto L69;
        r45 = MediaProtocol.RTMP;
        goto L79
    L69:
        if (r44 == 2) goto L76;
        if (r44 != 3) goto L72;
        r45 = MediaProtocol.HLS;
        goto L79
    L72:
        if (r44 != 4) goto L78;
        r45 = MediaProtocol.DASH;
        goto L79
    L76:
        r45 = MediaProtocol.FLV;
        goto L79
    L93:
        r115 = r115 + 1;
        r0 = r37;
        r21 = r39;
        r27 = r36;
        r4 = r310;
        r9 = null;
        goto L43
    L47:
        r119 = null;
        goto L48
    L94:
        r0 = r37;
        goto L33
    L41:
        r26 = false;
        goto L42
    L37:
        r112 = r9;
        goto L38
    L96:
        if (VodPlayer.isSupport265Decode() == true) goto L111;
        LinkedList<LineStreamInfo> r48 = new LinkedList();
        ArrayList r49 = new ArrayList();
        Iterator<T> r50 = r3.iterator();
    L99:
        if (r50.hasNext() == false) goto L106;
        Object r51 = r50.next();
        if (((LineStreamInfo) r51).getVideoCodec() == 1) goto L103;
        boolean r52 = true;
    L104:
        if (r52 == false) goto L99;
        r49.add(r51);
        goto L99
    L103:
        r52 = false;
        goto L104
    L106:
        Iterator r53 = r49.iterator();
    L108:
        if (r53.hasNext() == false) goto L110;
        r48.add((LineStreamInfo) r53.next());
        goto L108
    L110:
        return r48;
    L111:
        return r3;
    L29:
        if (r0.audienceCdnStatus != 2) goto L31;
        tv.athena.live.utils.a.f("VideoUtils", "handleRoomInfoV2 filter size == 0, and audienceCdnStatus : " + r0.audienceCdnStatus);
        r38.invoke(AudienceCDNStatus.END);
        goto L31
    }
}
