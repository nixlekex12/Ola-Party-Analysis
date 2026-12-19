package net.ihago.online.srv.online;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RandomGetOnlineUserRes extends AndroidMessage<RandomGetOnlineUserRes, Builder> {
    public static final ProtoAdapter<RandomGetOnlineUserRes> ADAPTER = null;
    public static final Parcelable.Creator<RandomGetOnlineUserRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.online.srv.online.OnlineStatus#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<OnlineStatus> online_list;

    public static final class Builder extends Message.Builder<RandomGetOnlineUserRes, Builder> {
        public List<OnlineStatus> online_list;

        public Builder() {
            this.online_list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RandomGetOnlineUserRes build() {
            return new RandomGetOnlineUserRes(this.online_list, super.buildUnknownFields());
        }

        public Builder online_list(List<OnlineStatus> r1) {
            Internal.checkElementsNotNull(r1);
            this.online_list = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RandomGetOnlineUserRes> r0 = ProtoAdapter.newMessageAdapter(RandomGetOnlineUserRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public RandomGetOnlineUserRes(List<OnlineStatus> r2) {
        this(r2, ByteString.EMPTY);
    }

    public RandomGetOnlineUserRes(List<OnlineStatus> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.online_list = Internal.immutableCopyOf("online_list", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RandomGetOnlineUserRes) == true) goto L8;
        return false;
    L8:
        RandomGetOnlineUserRes r6 = (RandomGetOnlineUserRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.online_list.equals(r6.online_list) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.online_list.hashCode();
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
        r0.online_list = Internal.copyOf(this.online_list);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
