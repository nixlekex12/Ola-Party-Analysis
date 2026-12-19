package ikxd.pkgame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class UserMatchToIMRecentRecordRes extends AndroidMessage<UserMatchToIMRecentRecordRes, Builder> {
    public static final ProtoAdapter<UserMatchToIMRecentRecordRes> ADAPTER = null;
    public static final Parcelable.Creator<UserMatchToIMRecentRecordRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "ikxd.pkgame.MatchRecordInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<MatchRecordInfo> matchRecord;

    public static final class Builder extends Message.Builder<UserMatchToIMRecentRecordRes, Builder> {
        public List<MatchRecordInfo> matchRecord;

        public Builder() {
            this.matchRecord = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UserMatchToIMRecentRecordRes build() {
            return new UserMatchToIMRecentRecordRes(this.matchRecord, super.buildUnknownFields());
        }

        public Builder matchRecord(List<MatchRecordInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.matchRecord = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UserMatchToIMRecentRecordRes> r0 = ProtoAdapter.newMessageAdapter(UserMatchToIMRecentRecordRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public UserMatchToIMRecentRecordRes(List<MatchRecordInfo> r2) {
        this(r2, ByteString.EMPTY);
    }

    public UserMatchToIMRecentRecordRes(List<MatchRecordInfo> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.matchRecord = Internal.immutableCopyOf("matchRecord", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserMatchToIMRecentRecordRes) == true) goto L8;
        return false;
    L8:
        UserMatchToIMRecentRecordRes r6 = (UserMatchToIMRecentRecordRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.matchRecord.equals(r6.matchRecord) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.matchRecord.hashCode();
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
        r0.matchRecord = Internal.copyOf(this.matchRecord);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
