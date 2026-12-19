package net.ihago.base.srv.strategy;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PullDiscoverUsersRes extends AndroidMessage<PullDiscoverUsersRes, Builder> {
    public static final ProtoAdapter<PullDiscoverUsersRes> ADAPTER = null;
    public static final Parcelable.Creator<PullDiscoverUsersRes> CREATOR = null;
    public static final String DEFAULT_TOKEN = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Page#ADAPTER", tag = 12)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 20)
    public final String token;

    @WireField(adapter = "net.ihago.base.srv.strategy.DiscoverUser#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<DiscoverUser> users;

    public static final class Builder extends Message.Builder<PullDiscoverUsersRes, Builder> {
        public Page page;
        public Result result;
        public String token;
        public List<DiscoverUser> users;

        public Builder() {
            this.users = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PullDiscoverUsersRes build() {
            return new PullDiscoverUsersRes(this.result, this.users, this.page, this.token, super.buildUnknownFields());
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }

        public Builder users(List<DiscoverUser> r1) {
            Internal.checkElementsNotNull(r1);
            this.users = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PullDiscoverUsersRes> r0 = ProtoAdapter.newMessageAdapter(PullDiscoverUsersRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public PullDiscoverUsersRes(Result r7, List<DiscoverUser> r8, Page r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public PullDiscoverUsersRes(Result r2, List<DiscoverUser> r3, Page r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.users = Internal.immutableCopyOf("users", r3);
        this.page = r4;
        this.token = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PullDiscoverUsersRes) == true) goto L8;
        return false;
    L8:
        PullDiscoverUsersRes r6 = (PullDiscoverUsersRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (this.users.equals(r6.users) == false) goto L19;
        if (Internal.equals(this.page, r6.page) == false) goto L19;
        if (Internal.equals(this.token, r6.token) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.users.hashCode()) * 37;
        Page r6 = this.page;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.token;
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
        r0.result = this.result;
        r0.users = Internal.copyOf(this.users);
        r0.page = this.page;
        r0.token = this.token;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
