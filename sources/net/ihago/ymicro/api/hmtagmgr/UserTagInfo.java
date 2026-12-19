package net.ihago.ymicro.api.hmtagmgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UserTagInfo extends AndroidMessage<UserTagInfo, Builder> {
    public static final ProtoAdapter<UserTagInfo> ADAPTER = null;
    public static final Parcelable.Creator<UserTagInfo> CREATOR = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 2)
    public final List<Integer> tag_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<UserTagInfo, Builder> {
        public List<Integer> tag_ids;
        public long uid;

        public Builder() {
            this.tag_ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UserTagInfo build() {
            return new UserTagInfo(Long.valueOf(this.uid), this.tag_ids, super.buildUnknownFields());
        }

        public Builder tag_ids(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.tag_ids = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UserTagInfo> r0 = ProtoAdapter.newMessageAdapter(UserTagInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
    }

    public UserTagInfo(Long r2, List<Integer> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public UserTagInfo(Long r2, List<Integer> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.uid = r2;
        this.tag_ids = Internal.immutableCopyOf("tag_ids", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserTagInfo) == true) goto L8;
        return false;
    L8:
        UserTagInfo r6 = (UserTagInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L15;
        if (this.tag_ids.equals(r6.tag_ids) == false) goto L15;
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
        int r4 = ((r1 + r3) * 37) + this.tag_ids.hashCode();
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
        r0.tag_ids = Internal.copyOf(this.tag_ids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
