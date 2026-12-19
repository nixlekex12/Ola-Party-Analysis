package net.ihago.base.srv.splash;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class SplashRankInfo extends AndroidMessage<SplashRankInfo, Builder> {
    public static final ProtoAdapter<SplashRankInfo> ADAPTER = null;
    public static final Parcelable.Creator<SplashRankInfo> CREATOR = null;
    public static final Long DEFAULT_EFFECTIVE_END = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long effective_end;

    @WireField(adapter = "net.ihago.base.srv.splash.SplashRankUserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<SplashRankUserInfo> users;

    public static final class Builder extends Message.Builder<SplashRankInfo, Builder> {
        public long effective_end;
        public List<SplashRankUserInfo> users;

        public Builder() {
            this.users = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SplashRankInfo build() {
            return new SplashRankInfo(this.users, Long.valueOf(this.effective_end), super.buildUnknownFields());
        }

        public Builder effective_end(Long r3) {
            this.effective_end = r3.longValue();
            return this;
        }

        public Builder users(List<SplashRankUserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.users = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SplashRankInfo> r0 = ProtoAdapter.newMessageAdapter(SplashRankInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_EFFECTIVE_END = 0L;
    }

    public SplashRankInfo(List<SplashRankUserInfo> r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public SplashRankInfo(List<SplashRankUserInfo> r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.users = Internal.immutableCopyOf("users", r2);
        this.effective_end = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SplashRankInfo) == true) goto L8;
        return false;
    L8:
        SplashRankInfo r6 = (SplashRankInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.users.equals(r6.users) == false) goto L15;
        if (Internal.equals(this.effective_end, r6.effective_end) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.users.hashCode()) * 37;
        Long r2 = this.effective_end;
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
        r0.users = Internal.copyOf(this.users);
        r0.effective_end = this.effective_end.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
