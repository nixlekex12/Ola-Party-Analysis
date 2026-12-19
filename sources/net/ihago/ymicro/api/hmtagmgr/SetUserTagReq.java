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
public final class SetUserTagReq extends AndroidMessage<SetUserTagReq, Builder> {
    public static final ProtoAdapter<SetUserTagReq> ADAPTER = null;
    public static final Parcelable.Creator<SetUserTagReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.ymicro.api.hmtagmgr.UserTagInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<UserTagInfo> user_tags;

    public static final class Builder extends Message.Builder<SetUserTagReq, Builder> {
        public List<UserTagInfo> user_tags;

        public Builder() {
            this.user_tags = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SetUserTagReq build() {
            return new SetUserTagReq(this.user_tags, super.buildUnknownFields());
        }

        public Builder user_tags(List<UserTagInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.user_tags = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SetUserTagReq> r0 = ProtoAdapter.newMessageAdapter(SetUserTagReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public SetUserTagReq(List<UserTagInfo> r2) {
        this(r2, ByteString.EMPTY);
    }

    public SetUserTagReq(List<UserTagInfo> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.user_tags = Internal.immutableCopyOf("user_tags", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SetUserTagReq) == true) goto L8;
        return false;
    L8:
        SetUserTagReq r6 = (SetUserTagReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.user_tags.equals(r6.user_tags) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.user_tags.hashCode();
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
        r0.user_tags = Internal.copyOf(this.user_tags);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
