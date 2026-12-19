package net.ihago.room.srv.follow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetEntranceNoticeRes extends AndroidMessage<GetEntranceNoticeRes, Builder> {
    public static final ProtoAdapter<GetEntranceNoticeRes> ADAPTER = null;
    public static final Parcelable.Creator<GetEntranceNoticeRes> CREATOR = null;
    public static final String DEFAULT_TOKEN = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.srv.follow.Error#ADAPTER", tag = 1)
    public final Error err;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String token;

    @WireField(adapter = "net.ihago.room.srv.follow.NoticeUserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<NoticeUserInfo> users;

    public static final class Builder extends Message.Builder<GetEntranceNoticeRes, Builder> {
        public Error err;
        public String token;
        public List<NoticeUserInfo> users;

        public Builder() {
            this.users = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetEntranceNoticeRes build() {
            return new GetEntranceNoticeRes(this.err, this.users, this.token, super.buildUnknownFields());
        }

        public Builder err(Error r1) {
            this.err = r1;
            return this;
        }

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }

        public Builder users(List<NoticeUserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.users = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetEntranceNoticeRes> r0 = ProtoAdapter.newMessageAdapter(GetEntranceNoticeRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetEntranceNoticeRes(Error r2, List<NoticeUserInfo> r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetEntranceNoticeRes(Error r2, List<NoticeUserInfo> r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.err = r2;
        this.users = Internal.immutableCopyOf("users", r3);
        this.token = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetEntranceNoticeRes) == true) goto L8;
        return false;
    L8:
        GetEntranceNoticeRes r6 = (GetEntranceNoticeRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.err, r6.err) == false) goto L17;
        if (this.users.equals(r6.users) == false) goto L17;
        if (Internal.equals(this.token, r6.token) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Error r2 = this.err;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.users.hashCode()) * 37;
        String r6 = this.token;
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
        r0.err = this.err;
        r0.users = Internal.copyOf(this.users);
        r0.token = this.token;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
