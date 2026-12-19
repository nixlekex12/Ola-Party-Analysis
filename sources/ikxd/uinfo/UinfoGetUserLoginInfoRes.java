package ikxd.uinfo;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class UinfoGetUserLoginInfoRes extends AndroidMessage<UinfoGetUserLoginInfoRes, Builder> {
    public static final ProtoAdapter<UinfoGetUserLoginInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<UinfoGetUserLoginInfoRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "ikxd.uinfo.LoginInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<LoginInfo> user_login_info;

    public static final class Builder extends Message.Builder<UinfoGetUserLoginInfoRes, Builder> {
        public List<LoginInfo> user_login_info;

        public Builder() {
            this.user_login_info = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UinfoGetUserLoginInfoRes build() {
            return new UinfoGetUserLoginInfoRes(this.user_login_info, super.buildUnknownFields());
        }

        public Builder user_login_info(List<LoginInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.user_login_info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UinfoGetUserLoginInfoRes> r0 = ProtoAdapter.newMessageAdapter(UinfoGetUserLoginInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public UinfoGetUserLoginInfoRes(List<LoginInfo> r2) {
        this(r2, ByteString.EMPTY);
    }

    public UinfoGetUserLoginInfoRes(List<LoginInfo> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.user_login_info = Internal.immutableCopyOf("user_login_info", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UinfoGetUserLoginInfoRes) == true) goto L8;
        return false;
    L8:
        UinfoGetUserLoginInfoRes r6 = (UinfoGetUserLoginInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.user_login_info.equals(r6.user_login_info) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.user_login_info.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.user_login_info = Internal.copyOf(this.user_login_info);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
