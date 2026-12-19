package net.ihago.money.api.micwave;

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
public final class GetCpMicEffectConfigRes extends AndroidMessage<GetCpMicEffectConfigRes, Builder> {
    public static final ProtoAdapter<GetCpMicEffectConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetCpMicEffectConfigRes> CREATOR = null;
    public static final String DEFAULT_AID = "";
    public static final Long DEFAULT_EFFECT_TTL = null;
    public static final String DEFAULT_TAB_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String aid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long effect_ttl;

    @WireField(adapter = "net.ihago.money.api.micwave.CpPropMeta#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<CpPropMeta> prop;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String tab_id;

    public static final class Builder extends Message.Builder<GetCpMicEffectConfigRes, Builder> {
        public String aid;
        public long effect_ttl;
        public List<CpPropMeta> prop;
        public Result result;
        public String tab_id;

        public Builder() {
            this.prop = Internal.newMutableList();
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
        public GetCpMicEffectConfigRes build() {
            return new GetCpMicEffectConfigRes(this.result, this.aid, this.prop, Long.valueOf(this.effect_ttl), this.tab_id, super.buildUnknownFields());
        }

        public Builder effect_ttl(Long r3) {
            this.effect_ttl = r3.longValue();
            return this;
        }

        public Builder prop(List<CpPropMeta> r1) {
            Internal.checkElementsNotNull(r1);
            this.prop = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder tab_id(String r1) {
            this.tab_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetCpMicEffectConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetCpMicEffectConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_EFFECT_TTL = 0L;
    }

    public GetCpMicEffectConfigRes(Result r8, String r9, List<CpPropMeta> r10, Long r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetCpMicEffectConfigRes(Result r2, String r3, List<CpPropMeta> r4, Long r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.aid = r3;
        this.prop = Internal.immutableCopyOf("prop", r4);
        this.effect_ttl = r5;
        this.tab_id = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetCpMicEffectConfigRes) == true) goto L8;
        return false;
    L8:
        GetCpMicEffectConfigRes r6 = (GetCpMicEffectConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.aid, r6.aid) == false) goto L21;
        if (this.prop.equals(r6.prop) == false) goto L21;
        if (Internal.equals(this.effect_ttl, r6.effect_ttl) == false) goto L21;
        if (Internal.equals(this.tab_id, r6.tab_id) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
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
        int r8 = (((r5 + r7) * 37) + this.prop.hashCode()) * 37;
        Long r9 = this.effect_ttl;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.tab_id;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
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
        r0.prop = Internal.copyOf(this.prop);
        r0.effect_ttl = this.effect_ttl.longValue();
        r0.tab_id = this.tab_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
