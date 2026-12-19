package net.ihago.room.srv.follow;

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
public final class IsEverUnFollowedRes extends AndroidMessage<IsEverUnFollowedRes, Builder> {
    public static final ProtoAdapter<IsEverUnFollowedRes> ADAPTER = null;
    public static final Parcelable.Creator<IsEverUnFollowedRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result res;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REPEATED, tag = 10)
    public final List<Boolean> unfollowed;

    public static final class Builder extends Message.Builder<IsEverUnFollowedRes, Builder> {
        public Result res;
        public List<Boolean> unfollowed;

        public Builder() {
            this.unfollowed = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public IsEverUnFollowedRes build() {
            return new IsEverUnFollowedRes(this.res, this.unfollowed, super.buildUnknownFields());
        }

        public Builder res(Result r1) {
            this.res = r1;
            return this;
        }

        public Builder unfollowed(List<Boolean> r1) {
            Internal.checkElementsNotNull(r1);
            this.unfollowed = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<IsEverUnFollowedRes> r0 = ProtoAdapter.newMessageAdapter(IsEverUnFollowedRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public IsEverUnFollowedRes(Result r2, List<Boolean> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public IsEverUnFollowedRes(Result r2, List<Boolean> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.res = r2;
        this.unfollowed = Internal.immutableCopyOf("unfollowed", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof IsEverUnFollowedRes) == true) goto L8;
        return false;
    L8:
        IsEverUnFollowedRes r6 = (IsEverUnFollowedRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.res, r6.res) == false) goto L15;
        if (this.unfollowed.equals(r6.unfollowed) == false) goto L15;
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
        int r4 = ((r1 + r3) * 37) + this.unfollowed.hashCode();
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
        r0.unfollowed = Internal.copyOf(this.unfollowed);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
