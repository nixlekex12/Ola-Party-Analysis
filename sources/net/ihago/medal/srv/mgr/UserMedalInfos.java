package net.ihago.medal.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UserMedalInfos extends AndroidMessage<UserMedalInfos, Builder> {
    public static final ProtoAdapter<UserMedalInfos> ADAPTER = null;
    public static final Parcelable.Creator<UserMedalInfos> CREATOR = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.medal.srv.mgr.MedalInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<MedalInfo> medal_infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<UserMedalInfos, Builder> {
        public List<MedalInfo> medal_infos;
        public long uid;

        public Builder() {
            this.medal_infos = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UserMedalInfos build() {
            return new UserMedalInfos(Long.valueOf(this.uid), this.medal_infos, super.buildUnknownFields());
        }

        public Builder medal_infos(List<MedalInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.medal_infos = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UserMedalInfos> r0 = ProtoAdapter.newMessageAdapter(UserMedalInfos.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
    }

    public UserMedalInfos(Long r2, List<MedalInfo> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public UserMedalInfos(Long r2, List<MedalInfo> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.uid = r2;
        this.medal_infos = Internal.immutableCopyOf("medal_infos", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserMedalInfos) == true) goto L8;
        return false;
    L8:
        UserMedalInfos r6 = (UserMedalInfos) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L15;
        if (this.medal_infos.equals(r6.medal_infos) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.medal_infos.hashCode();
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
        r0.uid = this.uid.longValue();
        r0.medal_infos = Internal.copyOf(this.medal_infos);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
