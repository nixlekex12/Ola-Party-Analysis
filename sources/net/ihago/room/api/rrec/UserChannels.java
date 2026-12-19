package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UserChannels extends AndroidMessage<UserChannels, Builder> {
    public static final ProtoAdapter<UserChannels> ADAPTER = null;
    public static final Parcelable.Creator<UserChannels> CREATOR = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public final List<String> bad_cids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> cids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final Map<String, String> fail_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<UserChannels, Builder> {
        public List<String> bad_cids;
        public List<String> cids;
        public Map<String, String> fail_msg;
        public long uid;

        public Builder() {
            this.cids = Internal.newMutableList();
            this.bad_cids = Internal.newMutableList();
            this.fail_msg = Internal.newMutableMap();
        }

        public Builder bad_cids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.bad_cids = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UserChannels build() {
            return new UserChannels(Long.valueOf(this.uid), this.cids, this.bad_cids, this.fail_msg, super.buildUnknownFields());
        }

        public Builder cids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.cids = r1;
            return this;
        }

        public Builder fail_msg(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.fail_msg = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UserChannels> r0 = ProtoAdapter.newMessageAdapter(UserChannels.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
    }

    public UserChannels(Long r7, List<String> r8, List<String> r9, Map<String, String> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public UserChannels(Long r2, List<String> r3, List<String> r4, Map<String, String> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.uid = r2;
        this.cids = Internal.immutableCopyOf("cids", r3);
        this.bad_cids = Internal.immutableCopyOf("bad_cids", r4);
        this.fail_msg = Internal.immutableCopyOf("fail_msg", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserChannels) == true) goto L8;
        return false;
    L8:
        UserChannels r6 = (UserChannels) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        if (this.cids.equals(r6.cids) == false) goto L19;
        if (this.bad_cids.equals(r6.bad_cids) == false) goto L19;
        if (this.fail_msg.equals(r6.fail_msg) == false) goto L19;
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
        int r4 = ((((((r1 + r3) * 37) + this.cids.hashCode()) * 37) + this.bad_cids.hashCode()) * 37) + this.fail_msg.hashCode();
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
        r0.cids = Internal.copyOf(this.cids);
        r0.bad_cids = Internal.copyOf(this.bad_cids);
        r0.fail_msg = Internal.copyOf(this.fail_msg);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
