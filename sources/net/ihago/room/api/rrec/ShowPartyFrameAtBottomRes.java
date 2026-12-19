package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ShowPartyFrameAtBottomRes extends AndroidMessage<ShowPartyFrameAtBottomRes, Builder> {
    public static final ProtoAdapter<ShowPartyFrameAtBottomRes> ADAPTER = null;
    public static final Parcelable.Creator<ShowPartyFrameAtBottomRes> CREATOR = null;
    public static final Boolean DEFAULT_SHOW = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean show;

    public static final class Builder extends Message.Builder<ShowPartyFrameAtBottomRes, Builder> {
        public Result result;
        public boolean show;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ShowPartyFrameAtBottomRes build() {
            return new ShowPartyFrameAtBottomRes(this.result, Boolean.valueOf(this.show), super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder show(Boolean r1) {
            this.show = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ShowPartyFrameAtBottomRes> r0 = ProtoAdapter.newMessageAdapter(ShowPartyFrameAtBottomRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SHOW = Boolean.FALSE;
    }

    public ShowPartyFrameAtBottomRes(Result r2, Boolean r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ShowPartyFrameAtBottomRes(Result r2, Boolean r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.show = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ShowPartyFrameAtBottomRes) == true) goto L8;
        return false;
    L8:
        ShowPartyFrameAtBottomRes r6 = (ShowPartyFrameAtBottomRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (Internal.equals(this.show, r6.show) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.show;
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
        r0.result = this.result;
        r0.show = this.show.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
