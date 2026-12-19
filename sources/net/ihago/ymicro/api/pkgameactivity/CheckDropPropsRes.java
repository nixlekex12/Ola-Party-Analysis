package net.ihago.ymicro.api.pkgameactivity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CheckDropPropsRes extends AndroidMessage<CheckDropPropsRes, Builder> {
    public static final ProtoAdapter<CheckDropPropsRes> ADAPTER = null;
    public static final Parcelable.Creator<CheckDropPropsRes> CREATOR = null;
    public static final String DEFAULT_ROOM_ID = "";
    public static final Boolean DEFAULT_WATCH_ADS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.ymicro.api.pkgameactivity.CardInfo#ADAPTER", tag = 10)
    public final CardInfo card;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String room_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean watch_ads;

    public static final class Builder extends Message.Builder<CheckDropPropsRes, Builder> {
        public CardInfo card;
        public Result result;
        public String room_id;
        public boolean watch_ads;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CheckDropPropsRes build() {
            return new CheckDropPropsRes(this.result, this.card, Boolean.valueOf(this.watch_ads), this.room_id, super.buildUnknownFields());
        }

        public Builder card(CardInfo r1) {
            this.card = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder room_id(String r1) {
            this.room_id = r1;
            return this;
        }

        public Builder watch_ads(Boolean r1) {
            this.watch_ads = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CheckDropPropsRes> r0 = ProtoAdapter.newMessageAdapter(CheckDropPropsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_WATCH_ADS = Boolean.FALSE;
    }

    public CheckDropPropsRes(Result r7, CardInfo r8, Boolean r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public CheckDropPropsRes(Result r2, CardInfo r3, Boolean r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.card = r3;
        this.watch_ads = r4;
        this.room_id = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CheckDropPropsRes) == true) goto L8;
        return false;
    L8:
        CheckDropPropsRes r6 = (CheckDropPropsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.card, r6.card) == false) goto L19;
        if (Internal.equals(this.watch_ads, r6.watch_ads) == false) goto L19;
        if (Internal.equals(this.room_id, r6.room_id) == false) goto L19;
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
        CardInfo r6 = this.card;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.watch_ads;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.room_id;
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
        r0.card = this.card;
        r0.watch_ads = this.watch_ads.booleanValue();
        r0.room_id = this.room_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
