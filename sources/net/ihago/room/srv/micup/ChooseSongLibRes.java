package net.ihago.room.srv.micup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ChooseSongLibRes extends AndroidMessage<ChooseSongLibRes, Builder> {
    public static final ProtoAdapter<ChooseSongLibRes> ADAPTER = null;
    public static final Parcelable.Creator<ChooseSongLibRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result res;

    public static final class Builder extends Message.Builder<ChooseSongLibRes, Builder> {
        public Result res;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ChooseSongLibRes build() {
            return new ChooseSongLibRes(this.res, super.buildUnknownFields());
        }

        public Builder res(Result r1) {
            this.res = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ChooseSongLibRes> r0 = ProtoAdapter.newMessageAdapter(ChooseSongLibRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ChooseSongLibRes(Result r2) {
        this(r2, ByteString.EMPTY);
    }

    public ChooseSongLibRes(Result r2, ByteString r3) {
        super(ADAPTER, r3);
        this.res = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChooseSongLibRes) == true) goto L8;
        return false;
    L8:
        ChooseSongLibRes r6 = (ChooseSongLibRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.res, r6.res) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.res;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.res = this.res;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
