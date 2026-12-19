package net.ihago.money.api.aipack;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetConfigRes extends AndroidMessage<GetConfigRes, Builder> {
    public static final ProtoAdapter<GetConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetConfigRes> CREATOR = null;
    public static final String DEFAULT_AID = "";
    public static final Long DEFAULT_TS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String aid;

    @WireField(adapter = "net.ihago.money.api.aipack.ChatMeta#ADAPTER", tag = 20)
    public final ChatMeta chat;

    @WireField(adapter = "net.ihago.money.api.aipack.NewUserMeta#ADAPTER", tag = 21)
    public final NewUserMeta new_user;

    @WireField(adapter = "net.ihago.money.api.aipack.PackMeta#ADAPTER", label = WireField.Label.REPEATED, tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final List<PackMeta> pack;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long ts;

    public static final class Builder extends Message.Builder<GetConfigRes, Builder> {
        public String aid;
        public ChatMeta chat;
        public NewUserMeta new_user;
        public List<PackMeta> pack;
        public Result result;
        public long ts;

        public Builder() {
            this.pack = Internal.newMutableList();
        }

        public Builder aid(String r1) {
            this.aid = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetConfigRes build() {
            return new GetConfigRes(this.result, this.aid, Long.valueOf(this.ts), this.chat, this.new_user, this.pack, super.buildUnknownFields());
        }

        public Builder chat(ChatMeta r1) {
            this.chat = r1;
            return this;
        }

        public Builder new_user(NewUserMeta r1) {
            this.new_user = r1;
            return this;
        }

        public Builder pack(List<PackMeta> r1) {
            Internal.checkElementsNotNull(r1);
            this.pack = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder ts(Long r3) {
            this.ts = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TS = 0L;
    }

    public GetConfigRes(Result r9, String r10, Long r11, ChatMeta r12, NewUserMeta r13, List<PackMeta> r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetConfigRes(Result r2, String r3, Long r4, ChatMeta r5, NewUserMeta r6, List<PackMeta> r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.aid = r3;
        this.ts = r4;
        this.chat = r5;
        this.new_user = r6;
        this.pack = Internal.immutableCopyOf("pack", r7);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetConfigRes) == true) goto L8;
        return false;
    L8:
        GetConfigRes r6 = (GetConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.aid, r6.aid) == false) goto L23;
        if (Internal.equals(this.ts, r6.ts) == false) goto L23;
        if (Internal.equals(this.chat, r6.chat) == false) goto L23;
        if (Internal.equals(this.new_user, r6.new_user) == false) goto L23;
        if (this.pack.equals(r6.pack) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.aid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.ts;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        ChatMeta r12 = this.chat;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        NewUserMeta r15 = this.new_user;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = ((r14 + r3) * 37) + this.pack.hashCode();
        this.hashCode = r16;
        return r16;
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
    L25:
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
        r0.aid = this.aid;
        r0.ts = this.ts.longValue();
        r0.chat = this.chat;
        r0.new_user = this.new_user;
        r0.pack = Internal.copyOf(this.pack);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
