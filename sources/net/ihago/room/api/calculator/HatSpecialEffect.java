package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class HatSpecialEffect extends AndroidMessage<HatSpecialEffect, Builder> {
    public static final ProtoAdapter<HatSpecialEffect> ADAPTER = null;
    public static final Parcelable.Creator<HatSpecialEffect> CREATOR = null;
    public static final Integer DEFAULT_EFFECT_ID = null;
    public static final Integer DEFAULT_EFFECT_STYLE = null;
    public static final String DEFAULT_EFFECT_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer effect_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer effect_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String effect_url;

    public static final class Builder extends Message.Builder<HatSpecialEffect, Builder> {
        public int effect_id;
        public int effect_style;
        public String effect_url;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public HatSpecialEffect build() {
            return new HatSpecialEffect(Integer.valueOf(this.effect_id), Integer.valueOf(this.effect_style), this.effect_url, super.buildUnknownFields());
        }

        public Builder effect_id(Integer r1) {
            this.effect_id = r1.intValue();
            return this;
        }

        public Builder effect_style(Integer r1) {
            this.effect_style = r1.intValue();
            return this;
        }

        public Builder effect_url(String r1) {
            this.effect_url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<HatSpecialEffect> r0 = ProtoAdapter.newMessageAdapter(HatSpecialEffect.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_EFFECT_ID = 0;
        DEFAULT_EFFECT_STYLE = 0;
    }

    public HatSpecialEffect(Integer r2, Integer r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public HatSpecialEffect(Integer r2, Integer r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.effect_id = r2;
        this.effect_style = r3;
        this.effect_url = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof HatSpecialEffect) == true) goto L8;
        return false;
    L8:
        HatSpecialEffect r6 = (HatSpecialEffect) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.effect_id, r6.effect_id) == false) goto L17;
        if (Internal.equals(this.effect_style, r6.effect_style) == false) goto L17;
        if (Internal.equals(this.effect_url, r6.effect_url) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.effect_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.effect_style;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.effect_url;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.effect_id = this.effect_id.intValue();
        r0.effect_style = this.effect_style.intValue();
        r0.effect_url = this.effect_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
