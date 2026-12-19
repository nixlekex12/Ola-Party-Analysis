package net.ihago.base.srv.strategy;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class TestAddDiscoverUserReq extends AndroidMessage<TestAddDiscoverUserReq, Builder> {
    public static final ProtoAdapter<TestAddDiscoverUserReq> ADAPTER = null;
    public static final Parcelable.Creator<TestAddDiscoverUserReq> CREATOR = null;
    public static final Long DEFAULT_CLEAN_USER_OLD_LIST = null;
    public static final Long DEFAULT_TARGET_UID = null;
    public static final Integer DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long clean_user_old_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long target_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> uids;

    public static final class Builder extends Message.Builder<TestAddDiscoverUserReq, Builder> {
        public long clean_user_old_list;
        public long target_uid;
        public int type;
        public List<Long> uids;

        public Builder() {
            this.uids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TestAddDiscoverUserReq build() {
            return new TestAddDiscoverUserReq(this.uids, Integer.valueOf(this.type), Long.valueOf(this.target_uid), Long.valueOf(this.clean_user_old_list), super.buildUnknownFields());
        }

        public Builder clean_user_old_list(Long r3) {
            this.clean_user_old_list = r3.longValue();
            return this;
        }

        public Builder target_uid(Long r3) {
            this.target_uid = r3.longValue();
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }

        public Builder uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<TestAddDiscoverUserReq> r0 = ProtoAdapter.newMessageAdapter(TestAddDiscoverUserReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0;
        DEFAULT_TARGET_UID = 0L;
        DEFAULT_CLEAN_USER_OLD_LIST = 0L;
    }

    public TestAddDiscoverUserReq(List<Long> r7, Integer r8, Long r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public TestAddDiscoverUserReq(List<Long> r2, Integer r3, Long r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.uids = Internal.immutableCopyOf("uids", r2);
        this.type = r3;
        this.target_uid = r4;
        this.clean_user_old_list = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TestAddDiscoverUserReq) == true) goto L8;
        return false;
    L8:
        TestAddDiscoverUserReq r6 = (TestAddDiscoverUserReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (this.uids.equals(r6.uids) == false) goto L19;
        if (Internal.equals(this.type, r6.type) == false) goto L19;
        if (Internal.equals(this.target_uid, r6.target_uid) == false) goto L19;
        if (Internal.equals(this.clean_user_old_list, r6.clean_user_old_list) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = ((unknownFields().hashCode() * 37) + this.uids.hashCode()) * 37;
        Integer r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.target_uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.clean_user_old_list;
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
        r0.uids = Internal.copyOf(this.uids);
        r0.type = this.type.intValue();
        r0.target_uid = this.target_uid.longValue();
        r0.clean_user_old_list = this.clean_user_old_list.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
