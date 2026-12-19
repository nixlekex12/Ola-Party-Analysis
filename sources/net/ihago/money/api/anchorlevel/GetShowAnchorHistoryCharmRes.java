package net.ihago.money.api.anchorlevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetShowAnchorHistoryCharmRes extends AndroidMessage<GetShowAnchorHistoryCharmRes, Builder> {
    public static final ProtoAdapter<GetShowAnchorHistoryCharmRes> ADAPTER = null;
    public static final Parcelable.Creator<GetShowAnchorHistoryCharmRes> CREATOR = null;
    public static final Long DEFAULT_CHARM = null;
    public static final String DEFAULT_GUIDANCE_JUMP_URL = "";
    public static final String DEFAULT_JUMP_URL = "";
    public static final Integer DEFAULT_TOP = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long charm;

    @WireField(adapter = "net.ihago.money.api.anchorlevel.GuidanceInfo#ADAPTER", tag = 14)
    public final GuidanceInfo guidance_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String guidance_jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String jump_url;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer top;

    @WireField(adapter = "net.ihago.money.api.anchorlevel.ViewerInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<ViewerInfo> top_infos;

    public static final class Builder extends Message.Builder<GetShowAnchorHistoryCharmRes, Builder> {
        public long charm;
        public GuidanceInfo guidance_info;
        public String guidance_jump_url;
        public String jump_url;
        public Result result;
        public int top;
        public List<ViewerInfo> top_infos;

        public Builder() {
            this.top_infos = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetShowAnchorHistoryCharmRes build() {
            return new GetShowAnchorHistoryCharmRes(this.result, Long.valueOf(this.charm), this.top_infos, Integer.valueOf(this.top), this.jump_url, this.guidance_info, this.guidance_jump_url, super.buildUnknownFields());
        }

        public Builder charm(Long r3) {
            this.charm = r3.longValue();
            return this;
        }

        public Builder guidance_info(GuidanceInfo r1) {
            this.guidance_info = r1;
            return this;
        }

        public Builder guidance_jump_url(String r1) {
            this.guidance_jump_url = r1;
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder top(Integer r1) {
            this.top = r1.intValue();
            return this;
        }

        public Builder top_infos(List<ViewerInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.top_infos = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetShowAnchorHistoryCharmRes> r0 = ProtoAdapter.newMessageAdapter(GetShowAnchorHistoryCharmRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CHARM = 0L;
        DEFAULT_TOP = 0;
    }

    public GetShowAnchorHistoryCharmRes(Result r10, Long r11, List<ViewerInfo> r12, Integer r13, String r14, GuidanceInfo r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetShowAnchorHistoryCharmRes(Result r2, Long r3, List<ViewerInfo> r4, Integer r5, String r6, GuidanceInfo r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.result = r2;
        this.charm = r3;
        this.top_infos = Internal.immutableCopyOf("top_infos", r4);
        this.top = r5;
        this.jump_url = r6;
        this.guidance_info = r7;
        this.guidance_jump_url = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetShowAnchorHistoryCharmRes) == true) goto L8;
        return false;
    L8:
        GetShowAnchorHistoryCharmRes r6 = (GetShowAnchorHistoryCharmRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L25;
        if (Internal.equals(this.charm, r6.charm) == false) goto L25;
        if (this.top_infos.equals(r6.top_infos) == false) goto L25;
        if (Internal.equals(this.top, r6.top) == false) goto L25;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L25;
        if (Internal.equals(this.guidance_info, r6.guidance_info) == false) goto L25;
        if (Internal.equals(this.guidance_jump_url, r6.guidance_jump_url) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.charm;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.top_infos.hashCode()) * 37;
        Integer r9 = this.top;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.jump_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        GuidanceInfo r15 = this.guidance_info;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.guidance_jump_url;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.charm = this.charm.longValue();
        r0.top_infos = Internal.copyOf(this.top_infos);
        r0.top = this.top.intValue();
        r0.jump_url = this.jump_url;
        r0.guidance_info = this.guidance_info;
        r0.guidance_jump_url = this.guidance_jump_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
