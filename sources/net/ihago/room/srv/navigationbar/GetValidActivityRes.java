package net.ihago.room.srv.navigationbar;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetValidActivityRes extends AndroidMessage<GetValidActivityRes, Builder> {
    public static final ProtoAdapter<GetValidActivityRes> ADAPTER = null;
    public static final Parcelable.Creator<GetValidActivityRes> CREATOR = null;
    public static final String DEFAULT_BG_URL = "";
    public static final String DEFAULT_BRAND_LOGO = "";
    public static final String DEFAULT_LIVE_BUTTON = "";
    public static final Boolean DEFAULT_LOOP_REPLAY = null;
    public static final Long DEFAULT_REPLAY_FROM = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String bg_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 18)
    public final String brand_logo;

    @WireField(adapter = "net.ihago.room.srv.navigationbar.IconInfo#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 16)
    public final Map<Integer, IconInfo> icon_infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String live_button;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 13)
    public final Boolean loop_replay;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 17)
    public final Long replay_from;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetValidActivityRes, Builder> {
        public String bg_url;
        public String brand_logo;
        public Map<Integer, IconInfo> icon_infos;
        public String live_button;
        public boolean loop_replay;
        public long replay_from;
        public Result result;

        public Builder() {
            this.icon_infos = Internal.newMutableMap();
        }

        public Builder bg_url(String r1) {
            this.bg_url = r1;
            return this;
        }

        public Builder brand_logo(String r1) {
            this.brand_logo = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetValidActivityRes build() {
            return new GetValidActivityRes(this.result, this.live_button, Boolean.valueOf(this.loop_replay), this.bg_url, this.icon_infos, Long.valueOf(this.replay_from), this.brand_logo, super.buildUnknownFields());
        }

        public Builder icon_infos(Map<Integer, IconInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.icon_infos = r1;
            return this;
        }

        public Builder live_button(String r1) {
            this.live_button = r1;
            return this;
        }

        public Builder loop_replay(Boolean r1) {
            this.loop_replay = r1.booleanValue();
            return this;
        }

        public Builder replay_from(Long r3) {
            this.replay_from = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetValidActivityRes> r0 = ProtoAdapter.newMessageAdapter(GetValidActivityRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LOOP_REPLAY = Boolean.FALSE;
        DEFAULT_REPLAY_FROM = 0L;
    }

    public GetValidActivityRes(Result r10, String r11, Boolean r12, String r13, Map<Integer, IconInfo> r14, Long r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetValidActivityRes(Result r2, String r3, Boolean r4, String r5, Map<Integer, IconInfo> r6, Long r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.result = r2;
        this.live_button = r3;
        this.loop_replay = r4;
        this.bg_url = r5;
        this.icon_infos = Internal.immutableCopyOf("icon_infos", r6);
        this.replay_from = r7;
        this.brand_logo = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetValidActivityRes) == true) goto L8;
        return false;
    L8:
        GetValidActivityRes r6 = (GetValidActivityRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L25;
        if (Internal.equals(this.live_button, r6.live_button) == false) goto L25;
        if (Internal.equals(this.loop_replay, r6.loop_replay) == false) goto L25;
        if (Internal.equals(this.bg_url, r6.bg_url) == false) goto L25;
        if (this.icon_infos.equals(r6.icon_infos) == false) goto L25;
        if (Internal.equals(this.replay_from, r6.replay_from) == false) goto L25;
        if (Internal.equals(this.brand_logo, r6.brand_logo) == false) goto L25;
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
        String r6 = this.live_button;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.loop_replay;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.bg_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this.icon_infos.hashCode()) * 37;
        Long r15 = this.replay_from;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.brand_logo;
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
        r0.live_button = this.live_button;
        r0.loop_replay = this.loop_replay.booleanValue();
        r0.bg_url = this.bg_url;
        r0.icon_infos = Internal.copyOf(this.icon_infos);
        r0.replay_from = this.replay_from.longValue();
        r0.brand_logo = this.brand_logo;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
