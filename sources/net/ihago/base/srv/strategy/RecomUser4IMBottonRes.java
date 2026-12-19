package net.ihago.base.srv.strategy;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class RecomUser4IMBottonRes extends AndroidMessage<RecomUser4IMBottonRes, Builder> {
    public static final ProtoAdapter<RecomUser4IMBottonRes> ADAPTER = null;
    public static final Parcelable.Creator<RecomUser4IMBottonRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.base.srv.strategy.RecomUserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<RecomUserInfo> users;

    public static final class Builder extends Message.Builder<RecomUser4IMBottonRes, Builder> {
        public Result result;
        public List<RecomUserInfo> users;

        public Builder() {
            this.users = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RecomUser4IMBottonRes build() {
            return new RecomUser4IMBottonRes(this.result, this.users, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder users(List<RecomUserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.users = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RecomUser4IMBottonRes> r0 = ProtoAdapter.newMessageAdapter(RecomUser4IMBottonRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public RecomUser4IMBottonRes(Result r2, List<RecomUserInfo> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public RecomUser4IMBottonRes(Result r2, List<RecomUserInfo> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.users = Internal.immutableCopyOf("users", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RecomUser4IMBottonRes) == true) goto L8;
        return false;
    L8:
        RecomUser4IMBottonRes r6 = (RecomUser4IMBottonRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (this.users.equals(r6.users) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.users.hashCode();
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
        r0.result = this.result;
        r0.users = Internal.copyOf(this.users);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
