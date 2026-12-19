package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PopupRecomReq extends AndroidMessage<PopupRecomReq, Builder> {
    public static final ProtoAdapter<PopupRecomReq> ADAPTER = null;
    public static final Parcelable.Creator<PopupRecomReq> CREATOR = null;
    public static final Boolean DEFAULT_NEW_STRATEGY = null;
    public static final Integer DEFAULT_TAB_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean new_strategy;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer tab_type;

    public static final class Builder extends Message.Builder<PopupRecomReq, Builder> {
        public boolean new_strategy;
        public int tab_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PopupRecomReq build() {
            return new PopupRecomReq(Boolean.valueOf(this.new_strategy), Integer.valueOf(this.tab_type), super.buildUnknownFields());
        }

        public Builder new_strategy(Boolean r1) {
            this.new_strategy = r1.booleanValue();
            return this;
        }

        public Builder tab_type(Integer r1) {
            this.tab_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PopupRecomReq> r0 = ProtoAdapter.newMessageAdapter(PopupRecomReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_NEW_STRATEGY = Boolean.FALSE;
        DEFAULT_TAB_TYPE = 0;
    }

    public PopupRecomReq(Boolean r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public PopupRecomReq(Boolean r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.new_strategy = r2;
        this.tab_type = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PopupRecomReq) == true) goto L8;
        return false;
    L8:
        PopupRecomReq r6 = (PopupRecomReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.new_strategy, r6.new_strategy) == false) goto L15;
        if (Internal.equals(this.tab_type, r6.tab_type) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.new_strategy;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.tab_type;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.new_strategy = this.new_strategy.booleanValue();
        r0.tab_type = this.tab_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
