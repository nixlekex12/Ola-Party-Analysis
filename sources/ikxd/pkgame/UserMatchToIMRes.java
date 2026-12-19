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
public final class UserMatchToIMRes extends AndroidMessage<UserMatchToIMRes, Builder> {
    public static final ProtoAdapter<UserMatchToIMRes> ADAPTER = null;
    public static final Parcelable.Creator<UserMatchToIMRes> CREATOR = null;
    public static final Long DEFAULT_HEARTBEAT_INTERVAL_SECONDS = null;
    public static final Long DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long heartbeat_interval_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 4)
    public final List<Long> recent_matched_uids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public final List<String> tips;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long type;

    public static final class Builder extends Message.Builder<UserMatchToIMRes, Builder> {
        public long heartbeat_interval_seconds;
        public List<Long> recent_matched_uids;
        public List<String> tips;
        public long type;

        public Builder() {
            this.tips = Internal.newMutableList();
            this.recent_matched_uids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UserMatchToIMRes build() {
            return new UserMatchToIMRes(Long.valueOf(this.heartbeat_interval_seconds), Long.valueOf(this.type), this.tips, this.recent_matched_uids, super.buildUnknownFields());
        }

        public Builder heartbeat_interval_seconds(Long r3) {
            this.heartbeat_interval_seconds = r3.longValue();
            return this;
        }

        public Builder recent_matched_uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.recent_matched_uids = r1;
            return this;
        }

        public Builder tips(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.tips = r1;
            return this;
        }

        public Builder type(Long r3) {
            this.type = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UserMatchToIMRes> r0 = ProtoAdapter.newMessageAdapter(UserMatchToIMRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_HEARTBEAT_INTERVAL_SECONDS = 0L;
        DEFAULT_TYPE = 0L;
    }

    public UserMatchToIMRes(Long r7, Long r8, List<String> r9, List<Long> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public UserMatchToIMRes(Long r2, Long r3, List<String> r4, List<Long> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.heartbeat_interval_seconds = r2;
        this.type = r3;
        this.tips = Internal.immutableCopyOf("tips", r4);
        this.recent_matched_uids = Internal.immutableCopyOf("recent_matched_uids", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserMatchToIMRes) == true) goto L8;
        return false;
    L8:
        UserMatchToIMRes r6 = (UserMatchToIMRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.heartbeat_interval_seconds, r6.heartbeat_interval_seconds) == false) goto L19;
        if (Internal.equals(this.type, r6.type) == false) goto L19;
        if (this.tips.equals(r6.tips) == false) goto L19;
        if (this.recent_matched_uids.equals(r6.recent_matched_uids) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.heartbeat_interval_seconds;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.type;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((((r5 + r3) * 37) + this.tips.hashCode()) * 37) + this.recent_matched_uids.hashCode();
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
        r0.heartbeat_interval_seconds = this.heartbeat_interval_seconds.longValue();
        r0.type = this.type.longValue();
        r0.tips = Internal.copyOf(this.tips);
        r0.recent_matched_uids = Internal.copyOf(this.recent_matched_uids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
