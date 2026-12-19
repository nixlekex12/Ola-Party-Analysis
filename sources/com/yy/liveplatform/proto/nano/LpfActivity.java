package com.yy.liveplatform.proto.nano;

import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.a;
import com.google.protobuf.nano.f;
import com.google.protobuf.nano.h;
import com.google.protobuf.nano.k;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public interface LpfActivity {

    public static final class ActivityWindowListBroadcast extends h {
        private static volatile ActivityWindowListBroadcast[] _emptyArray;
        public String activityWindowData;
        public String showUrl;

        public ActivityWindowListBroadcast() {
            clear();
        }

        public static ActivityWindowListBroadcast[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new ActivityWindowListBroadcast[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static ActivityWindowListBroadcast parseFrom(a r1) throws IOException {
            return new ActivityWindowListBroadcast().mergeFrom(r1);
        }

        public static ActivityWindowListBroadcast parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (ActivityWindowListBroadcast) h.mergeFrom(new ActivityWindowListBroadcast(), r1);
        }

        public ActivityWindowListBroadcast clear() {
            this.activityWindowData = "";
            this.showUrl = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            if (this.activityWindowData.equals("") == true) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(1, this.activityWindowData);
        L6:
            if (this.showUrl.equals("") == false) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeStringSize(2, this.showUrl);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public ActivityWindowListBroadcast mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L13;
            if (r0 != 10) goto L7;
            this.activityWindowData = r3.readString();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.showUrl = r3.readString();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L13:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r4) throws IOException {
            if (this.activityWindowData.equals("") == true) goto L6;
            r4.writeString(1, this.activityWindowData);
        L6:
            if (this.showUrl.equals("") == true) goto L8;
            r4.writeString(2, this.showUrl);
        L8:
            super.writeTo(r4);
        }
    }

    public static final class IfActivityWindowPresentReq extends h {
        private static volatile IfActivityWindowPresentReq[] _emptyArray;
        public boolean anchorFlag;
        public long sid;

        public IfActivityWindowPresentReq() {
            clear();
        }

        public static IfActivityWindowPresentReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new IfActivityWindowPresentReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static IfActivityWindowPresentReq parseFrom(a r1) throws IOException {
            return new IfActivityWindowPresentReq().mergeFrom(r1);
        }

        public static IfActivityWindowPresentReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (IfActivityWindowPresentReq) h.mergeFrom(new IfActivityWindowPresentReq(), r1);
        }

        public IfActivityWindowPresentReq clear() {
            this.anchorFlag = false;
            this.sid = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            boolean r1 = this.anchorFlag;
            if (r1 == false) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeBoolSize(1, r1);
        L5:
            long r2 = this.sid;
            if (r2 != 0) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeInt64Size(2, r2);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public IfActivityWindowPresentReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L13;
            if (r0 != 8) goto L7;
            this.anchorFlag = r3.readBool();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.sid = r3.readInt64();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L13:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            boolean r0 = this.anchorFlag;
            if (r0 == false) goto L5;
            r6.writeBool(1, r0);
        L5:
            long r1 = this.sid;
            if (r1 == 0) goto L8;
            r6.writeInt64(2, r1);
        L8:
            super.writeTo(r6);
        }
    }

    public static final class IfActivityWindowPresentResp extends h {
        private static volatile IfActivityWindowPresentResp[] _emptyArray;
        public String activityInfos;
        public int code;
        public boolean ifPresent;
        public String message;
        public String showUrl;

        public IfActivityWindowPresentResp() {
            clear();
        }

        public static IfActivityWindowPresentResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new IfActivityWindowPresentResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static IfActivityWindowPresentResp parseFrom(a r1) throws IOException {
            return new IfActivityWindowPresentResp().mergeFrom(r1);
        }

        public static IfActivityWindowPresentResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (IfActivityWindowPresentResp) h.mergeFrom(new IfActivityWindowPresentResp(), r1);
        }

        public IfActivityWindowPresentResp clear() {
            this.code = 0;
            this.message = "";
            this.ifPresent = false;
            this.showUrl = "";
            this.activityInfos = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.code;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.message.equals("") == true) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        L8:
            boolean r2 = this.ifPresent;
            if (r2 == false) goto L12;
            r0 = r0 + CodedOutputByteBufferNano.computeBoolSize(3, r2);
        L12:
            if (this.showUrl.equals("") == true) goto L15;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(4, this.showUrl);
        L15:
            if (this.activityInfos.equals("") == false) goto L17;
            return r0;
        L17:
            return r0 + CodedOutputByteBufferNano.computeStringSize(5, this.activityInfos);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public IfActivityWindowPresentResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L22;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            this.ifPresent = r3.readBool();
            goto L2
        L11:
            if (r0 != 34) goto L13;
            this.showUrl = r3.readString();
            goto L2
        L13:
            if (r0 != 42) goto L15;
            this.activityInfos = r3.readString();
            goto L2
        L15:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L22:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r4) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r4.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r4.writeString(2, this.message);
        L8:
            boolean r1 = this.ifPresent;
            if (r1 == false) goto L12;
            r4.writeBool(3, r1);
        L12:
            if (this.showUrl.equals("") == true) goto L15;
            r4.writeString(4, this.showUrl);
        L15:
            if (this.activityInfos.equals("") == true) goto L17;
            r4.writeString(5, this.activityInfos);
        L17:
            super.writeTo(r4);
        }
    }
}
