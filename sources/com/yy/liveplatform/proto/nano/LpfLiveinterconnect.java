package com.yy.liveplatform.proto.nano;

import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.a;
import com.google.protobuf.nano.f;
import com.google.protobuf.nano.g;
import com.google.protobuf.nano.h;
import com.google.protobuf.nano.k;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public interface LpfLiveinterconnect {

    public static final class ApplyConnectHeartbeatReq extends h {
        private static volatile ApplyConnectHeartbeatReq[] _emptyArray;
        public long anchorUid;
        public int businessType;
        public long sid;

        public ApplyConnectHeartbeatReq() {
            clear();
        }

        public static ApplyConnectHeartbeatReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new ApplyConnectHeartbeatReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static ApplyConnectHeartbeatReq parseFrom(a r1) throws IOException {
            return new ApplyConnectHeartbeatReq().mergeFrom(r1);
        }

        public static ApplyConnectHeartbeatReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (ApplyConnectHeartbeatReq) h.mergeFrom(new ApplyConnectHeartbeatReq(), r1);
        }

        public ApplyConnectHeartbeatReq clear() {
            this.anchorUid = 0;
            this.sid = 0;
            this.businessType = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.anchorUid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            long r2 = this.sid;
            if (r2 == 0) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(2, r2);
        L8:
            int r3 = this.businessType;
            if (r3 != 0) goto L11;
            return r0;
        L11:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(3, r3);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public ApplyConnectHeartbeatReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L16;
            if (r0 != 8) goto L7;
            this.anchorUid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.sid = r3.readInt64();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            this.businessType = r3.readInt32();
            goto L2
        L11:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L16:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.anchorUid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            long r1 = this.sid;
            if (r1 == 0) goto L8;
            r6.writeInt64(2, r1);
        L8:
            int r2 = this.businessType;
            if (r2 == 0) goto L11;
            r6.writeInt32(3, r2);
        L11:
            super.writeTo(r6);
        }
    }

    public static final class ApplyConnectHeartbeatResp extends h {
        private static volatile ApplyConnectHeartbeatResp[] _emptyArray;
        public int code;
        public String message;

        public ApplyConnectHeartbeatResp() {
            clear();
        }

        public static ApplyConnectHeartbeatResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new ApplyConnectHeartbeatResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static ApplyConnectHeartbeatResp parseFrom(a r1) throws IOException {
            return new ApplyConnectHeartbeatResp().mergeFrom(r1);
        }

        public static ApplyConnectHeartbeatResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (ApplyConnectHeartbeatResp) h.mergeFrom(new ApplyConnectHeartbeatResp(), r1);
        }

        public ApplyConnectHeartbeatResp clear() {
            this.code = 0;
            this.message = "";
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
            if (this.message.equals("") == false) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public ApplyConnectHeartbeatResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L13;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L13:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r3.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r3.writeString(2, this.message);
        L8:
            super.writeTo(r3);
        }
    }

    public static final class ApplyConnectReq extends h {
        private static volatile ApplyConnectReq[] _emptyArray;
        public long anchorUid;
        public int businessType;
        public int opType;
        public long sid;

        public ApplyConnectReq() {
            clear();
        }

        public static ApplyConnectReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new ApplyConnectReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static ApplyConnectReq parseFrom(a r1) throws IOException {
            return new ApplyConnectReq().mergeFrom(r1);
        }

        public static ApplyConnectReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (ApplyConnectReq) h.mergeFrom(new ApplyConnectReq(), r1);
        }

        public ApplyConnectReq clear() {
            this.anchorUid = 0;
            this.sid = 0;
            this.businessType = 0;
            this.opType = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.anchorUid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            long r2 = this.sid;
            if (r2 == 0) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(2, r2);
        L8:
            int r3 = this.businessType;
            if (r3 == 0) goto L11;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(3, r3);
        L11:
            int r4 = this.opType;
            if (r4 != 0) goto L14;
            return r0;
        L14:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(4, r4);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public ApplyConnectReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L24;
            if (r0 != 8) goto L7;
            this.anchorUid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.sid = r3.readInt64();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            this.businessType = r3.readInt32();
            goto L2
        L11:
            if (r0 != 32) goto L13;
            int r1 = r3.readInt32();
            if (r1 == 0) goto L20;
            if (r1 != 1) goto L2;
        L20:
            this.opType = r1;
            goto L2
        L13:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L24:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.anchorUid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            long r1 = this.sid;
            if (r1 == 0) goto L8;
            r6.writeInt64(2, r1);
        L8:
            int r2 = this.businessType;
            if (r2 == 0) goto L11;
            r6.writeInt32(3, r2);
        L11:
            int r3 = this.opType;
            if (r3 == 0) goto L14;
            r6.writeInt32(4, r3);
        L14:
            super.writeTo(r6);
        }
    }

    public static final class ApplyConnectResp extends h {
        private static volatile ApplyConnectResp[] _emptyArray;
        public LiveInterconnectInfo[] applyList;
        public int code;
        public String message;

        public ApplyConnectResp() {
            clear();
        }

        public static ApplyConnectResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new ApplyConnectResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static ApplyConnectResp parseFrom(a r1) throws IOException {
            return new ApplyConnectResp().mergeFrom(r1);
        }

        public static ApplyConnectResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (ApplyConnectResp) h.mergeFrom(new ApplyConnectResp(), r1);
        }

        public ApplyConnectResp clear() {
            this.code = 0;
            this.message = "";
            this.applyList = LiveInterconnectInfo.emptyArray();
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
            LiveInterconnectInfo[] r2 = this.applyList;
            if (r2 != null) goto L11;
        L19:
            return r0;
        L11:
            if (r2.length <= 0) goto L19;
            int r3 = 0;
        L13:
            LiveInterconnectInfo[] r4 = this.applyList;
            if (r3 >= r4.length) goto L19;
            LiveInterconnectInfo r5 = r4[r3];
            if (r5 == null) goto L18;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(3, r5);
        L18:
            r3 = r3 + 1;
            goto L13
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public ApplyConnectResp mergeFrom(a r6) throws IOException {
        L2:
            int r0 = r6.readTag();
            if (r0 == 0) goto L26;
            if (r0 != 8) goto L7;
            this.code = r6.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r6.readString();
            goto L2
        L9:
            if (r0 != 26) goto L11;
            int r1 = k.getRepeatedFieldArrayLength(r6, 26);
            LiveInterconnectInfo[] r2 = this.applyList;
            if (r2 != null) goto L16;
            int r3 = 0;
        L17:
            int r4 = r1 + r3;
            LiveInterconnectInfo[] r5 = new LiveInterconnectInfo[r4];
            if (r3 == 0) goto L21;
            System.arraycopy(r2, 0, r5, 0, r3);
        L21:
            if (r3 >= (r4 - 1)) goto L23;
            LiveInterconnectInfo r7 = new LiveInterconnectInfo();
            r5[r3] = r7;
            r6.readMessage(r7);
            r6.readTag();
            r3 = r3 + 1;
            goto L21
        L23:
            LiveInterconnectInfo r8 = new LiveInterconnectInfo();
            r5[r3] = r8;
            r6.readMessage(r8);
            this.applyList = r5;
            goto L2
        L16:
            r3 = r2.length;
            goto L17
        L11:
            if (k.parseUnknownField(r6, r0) == true) goto L2;
            return this;
        L26:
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
            LiveInterconnectInfo[] r1 = this.applyList;
            if (r1 != null) goto L11;
        L19:
            super.writeTo(r4);
            return;
        L11:
            if (r1.length <= 0) goto L19;
            int r2 = 0;
        L13:
            LiveInterconnectInfo[] r3 = this.applyList;
            if (r2 >= r3.length) goto L19;
            LiveInterconnectInfo r5 = r3[r2];
            if (r5 == null) goto L18;
            r4.writeMessage(3, r5);
        L18:
            r2 = r2 + 1;
            goto L13
        }
    }

    public static final class ApplyConnectUpdateUnicast extends h {
        private static volatile ApplyConnectUpdateUnicast[] _emptyArray;
        public LiveInterconnectInfo[] applyList;

        public ApplyConnectUpdateUnicast() {
            clear();
        }

        public static ApplyConnectUpdateUnicast[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new ApplyConnectUpdateUnicast[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static ApplyConnectUpdateUnicast parseFrom(a r1) throws IOException {
            return new ApplyConnectUpdateUnicast().mergeFrom(r1);
        }

        public static ApplyConnectUpdateUnicast parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (ApplyConnectUpdateUnicast) h.mergeFrom(new ApplyConnectUpdateUnicast(), r1);
        }

        public ApplyConnectUpdateUnicast clear() {
            this.applyList = LiveInterconnectInfo.emptyArray();
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            LiveInterconnectInfo[] r1 = this.applyList;
            if (r1 != null) goto L5;
        L13:
            return r0;
        L5:
            if (r1.length <= 0) goto L13;
            int r2 = 0;
        L7:
            LiveInterconnectInfo[] r3 = this.applyList;
            if (r2 >= r3.length) goto L13;
            LiveInterconnectInfo r4 = r3[r2];
            if (r4 == null) goto L12;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(1, r4);
        L12:
            r2 = r2 + 1;
            goto L7
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public ApplyConnectUpdateUnicast mergeFrom(a r6) throws IOException {
        L2:
            int r0 = r6.readTag();
            if (r0 == 0) goto L20;
            if (r0 != 10) goto L7;
            int r1 = k.getRepeatedFieldArrayLength(r6, 10);
            LiveInterconnectInfo[] r2 = this.applyList;
            if (r2 != null) goto L12;
            int r3 = 0;
        L13:
            int r4 = r1 + r3;
            LiveInterconnectInfo[] r5 = new LiveInterconnectInfo[r4];
            if (r3 == 0) goto L17;
            System.arraycopy(r2, 0, r5, 0, r3);
        L17:
            if (r3 >= (r4 - 1)) goto L19;
            LiveInterconnectInfo r7 = new LiveInterconnectInfo();
            r5[r3] = r7;
            r6.readMessage(r7);
            r6.readTag();
            r3 = r3 + 1;
            goto L17
        L19:
            LiveInterconnectInfo r8 = new LiveInterconnectInfo();
            r5[r3] = r8;
            r6.readMessage(r8);
            this.applyList = r5;
            goto L2
        L12:
            r3 = r2.length;
            goto L13
        L7:
            if (k.parseUnknownField(r6, r0) == true) goto L2;
            return this;
        L20:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r4) throws IOException {
            LiveInterconnectInfo[] r0 = this.applyList;
            if (r0 != null) goto L5;
        L13:
            super.writeTo(r4);
            return;
        L5:
            if (r0.length <= 0) goto L13;
            int r1 = 0;
        L7:
            LiveInterconnectInfo[] r2 = this.applyList;
            if (r1 >= r2.length) goto L13;
            LiveInterconnectInfo r3 = r2[r1];
            if (r3 == null) goto L12;
            r4.writeMessage(1, r3);
        L12:
            r1 = r1 + 1;
            goto L7
        }
    }

    public static final class BatchInviteLiveInterconnectReq extends h {
        private static volatile BatchInviteLiveInterconnectReq[] _emptyArray;
        public int businessType;
        public String extend;
        public long[] inviteUids;
        public int mediaType;
        public int position;
        public long sid;

        public BatchInviteLiveInterconnectReq() {
            clear();
        }

        public static BatchInviteLiveInterconnectReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new BatchInviteLiveInterconnectReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static BatchInviteLiveInterconnectReq parseFrom(a r1) throws IOException {
            return new BatchInviteLiveInterconnectReq().mergeFrom(r1);
        }

        public static BatchInviteLiveInterconnectReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (BatchInviteLiveInterconnectReq) h.mergeFrom(new BatchInviteLiveInterconnectReq(), r1);
        }

        public BatchInviteLiveInterconnectReq clear() {
            this.sid = 0;
            this.inviteUids = k.EMPTY_LONG_ARRAY;
            this.businessType = 0;
            this.extend = "";
            this.position = 0;
            this.mediaType = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.sid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            long[] r2 = this.inviteUids;
            if (r2 != null) goto L8;
        L14:
            int r3 = this.businessType;
            if (r3 == 0) goto L18;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(3, r3);
        L18:
            if (this.extend.equals("") == true) goto L20;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(4, this.extend);
        L20:
            int r4 = this.position;
            if (r4 == 0) goto L23;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(5, r4);
        L23:
            int r5 = this.mediaType;
            if (r5 != 0) goto L26;
            return r0;
        L26:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(6, r5);
        L8:
            if (r2.length <= 0) goto L14;
            int r6 = 0;
            int r7 = 0;
        L10:
            long[] r8 = this.inviteUids;
            if (r6 >= r8.length) goto L13;
            r7 = r7 + CodedOutputByteBufferNano.computeInt64SizeNoTag(r8[r6]);
            r6 = r6 + 1;
            goto L10
        L13:
            r0 = (r0 + r7) + (r8.length * 1);
            goto L14
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public BatchInviteLiveInterconnectReq mergeFrom(a r7) throws IOException {
        L2:
            int r0 = r7.readTag();
            if (r0 == 0) goto L60;
            if (r0 != 8) goto L7;
            this.sid = r7.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            int r1 = k.getRepeatedFieldArrayLength(r7, 16);
            long[] r2 = this.inviteUids;
            if (r2 != null) goto L51;
            int r3 = 0;
        L52:
            int r4 = r1 + r3;
            long[] r5 = new long[r4];
            if (r3 == 0) goto L56;
            System.arraycopy(r2, 0, r5, 0, r3);
        L56:
            if (r3 >= (r4 - 1)) goto L58;
            r5[r3] = r7.readInt64();
            r7.readTag();
            r3 = r3 + 1;
            goto L56
        L58:
            r5[r3] = r7.readInt64();
            this.inviteUids = r5;
            goto L2
        L51:
            r3 = r2.length;
            goto L52
        L9:
            if (r0 != 18) goto L11;
            int r6 = r7.pushLimit(r7.readRawVarint32());
            int r8 = r7.getPosition();
            int r9 = 0;
        L36:
            if (r7.getBytesUntilLimit() <= 0) goto L38;
            r7.readInt64();
            r9 = r9 + 1;
            goto L36
        L38:
            r7.rewindToPosition(r8);
            long[] r10 = this.inviteUids;
            if (r10 != null) goto L41;
            int r11 = 0;
        L42:
            int r12 = r9 + r11;
            long[] r13 = new long[r12];
            if (r11 == 0) goto L45;
            System.arraycopy(r10, 0, r13, 0, r11);
        L45:
            if (r11 >= r12) goto L47;
            r13[r11] = r7.readInt64();
            r11 = r11 + 1;
            goto L45
        L47:
            this.inviteUids = r13;
            r7.popLimit(r6);
            goto L2
        L41:
            r11 = r10.length;
            goto L42
        L11:
            if (r0 != 24) goto L13;
            this.businessType = r7.readInt32();
            goto L2
        L13:
            if (r0 != 34) goto L15;
            this.extend = r7.readString();
            goto L2
        L15:
            if (r0 != 40) goto L17;
            this.position = r7.readInt32();
            goto L2
        L17:
            if (r0 != 48) goto L19;
            int r14 = r7.readInt32();
            if (r14 == 0) goto L30;
            if (r14 == 1) goto L30;
            if (r14 == 2) goto L30;
            if (r14 != 3) goto L2;
        L30:
            this.mediaType = r14;
            goto L2
        L19:
            if (k.parseUnknownField(r7, r0) == true) goto L2;
            return this;
        L60:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.sid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            long[] r1 = this.inviteUids;
            if (r1 != null) goto L8;
        L13:
            int r2 = this.businessType;
            if (r2 == 0) goto L17;
            r6.writeInt32(3, r2);
        L17:
            if (this.extend.equals("") == true) goto L19;
            r6.writeString(4, this.extend);
        L19:
            int r3 = this.position;
            if (r3 == 0) goto L22;
            r6.writeInt32(5, r3);
        L22:
            int r4 = this.mediaType;
            if (r4 == 0) goto L25;
            r6.writeInt32(6, r4);
        L25:
            super.writeTo(r6);
            return;
        L8:
            if (r1.length <= 0) goto L13;
            int r5 = 0;
        L10:
            long[] r7 = this.inviteUids;
            if (r5 >= r7.length) goto L13;
            r6.writeInt64(2, r7[r5]);
            r5 = r5 + 1;
            goto L10
        }
    }

    public static final class BatchInviteLiveInterconnectResp extends h {
        private static volatile BatchInviteLiveInterconnectResp[] _emptyArray;
        public int code;
        public Map<Long, String> extendMap;
        public Map<Long, LiveInterconnectInfo> inviteUserInfoMap;
        public String message;
        public int waitSeconds;

        public BatchInviteLiveInterconnectResp() {
            clear();
        }

        public static BatchInviteLiveInterconnectResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new BatchInviteLiveInterconnectResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static BatchInviteLiveInterconnectResp parseFrom(a r1) throws IOException {
            return new BatchInviteLiveInterconnectResp().mergeFrom(r1);
        }

        public static BatchInviteLiveInterconnectResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (BatchInviteLiveInterconnectResp) h.mergeFrom(new BatchInviteLiveInterconnectResp(), r1);
        }

        public BatchInviteLiveInterconnectResp clear() {
            this.code = 0;
            this.message = "";
            this.inviteUserInfoMap = null;
            this.waitSeconds = 0;
            this.extendMap = null;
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
            Map<Long, LiveInterconnectInfo> r2 = this.inviteUserInfoMap;
            if (r2 == null) goto L11;
            r0 = r0 + f.computeMapFieldSize(r2, 3, 3, 11);
        L11:
            int r3 = this.waitSeconds;
            if (r3 == 0) goto L14;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(4, r3);
        L14:
            Map<Long, String> r4 = this.extendMap;
            if (r4 != null) goto L17;
            return r0;
        L17:
            return r0 + f.computeMapFieldSize(r4, 5, 3, 9);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public BatchInviteLiveInterconnectResp mergeFrom(a r10) throws IOException {
            g.c r8 = g.getMapFactory();
        L3:
            int r0 = r10.readTag();
            if (r0 == 0) goto L23;
            if (r0 != 8) goto L8;
            this.code = r10.readInt32();
            goto L3
        L8:
            if (r0 != 18) goto L10;
            this.message = r10.readString();
            goto L3
        L10:
            if (r0 != 26) goto L12;
            this.inviteUserInfoMap = f.mergeMapEntry(r10, this.inviteUserInfoMap, r8, 3, 11, new LiveInterconnectInfo(), 8, 18);
            goto L3
        L12:
            if (r0 != 32) goto L14;
            this.waitSeconds = r10.readInt32();
            goto L3
        L14:
            if (r0 != 42) goto L16;
            this.extendMap = f.mergeMapEntry(r10, this.extendMap, r8, 3, 9, null, 8, 18);
            goto L3
        L16:
            if (k.parseUnknownField(r10, r0) == true) goto L3;
            return this;
        L23:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r5) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r5.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r5.writeString(2, this.message);
        L8:
            Map<Long, LiveInterconnectInfo> r1 = this.inviteUserInfoMap;
            if (r1 == null) goto L11;
            f.serializeMapField(r5, r1, 3, 3, 11);
        L11:
            int r2 = this.waitSeconds;
            if (r2 == 0) goto L14;
            r5.writeInt32(4, r2);
        L14:
            Map<Long, String> r3 = this.extendMap;
            if (r3 == null) goto L17;
            f.serializeMapField(r5, r3, 5, 3, 9);
        L17:
            super.writeTo(r5);
        }
    }

    public static final class CloseLiveInterconnectReq extends h {
        private static volatile CloseLiveInterconnectReq[] _emptyArray;
        public int businessType;
        public long closeUid;
        public String extend;
        public long sid;

        public CloseLiveInterconnectReq() {
            clear();
        }

        public static CloseLiveInterconnectReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new CloseLiveInterconnectReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static CloseLiveInterconnectReq parseFrom(a r1) throws IOException {
            return new CloseLiveInterconnectReq().mergeFrom(r1);
        }

        public static CloseLiveInterconnectReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (CloseLiveInterconnectReq) h.mergeFrom(new CloseLiveInterconnectReq(), r1);
        }

        public CloseLiveInterconnectReq clear() {
            this.sid = 0;
            this.businessType = 0;
            this.closeUid = 0;
            this.extend = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.sid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            int r2 = this.businessType;
            if (r2 == 0) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(2, r2);
        L8:
            long r3 = this.closeUid;
            if (r3 == 0) goto L12;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(3, r3);
        L12:
            if (this.extend.equals("") == false) goto L14;
            return r0;
        L14:
            return r0 + CodedOutputByteBufferNano.computeStringSize(4, this.extend);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public CloseLiveInterconnectReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L19;
            if (r0 != 8) goto L7;
            this.sid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.businessType = r3.readInt32();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            this.closeUid = r3.readInt64();
            goto L2
        L11:
            if (r0 != 34) goto L13;
            this.extend = r3.readString();
            goto L2
        L13:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L19:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.sid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            int r1 = this.businessType;
            if (r1 == 0) goto L8;
            r6.writeInt32(2, r1);
        L8:
            long r2 = this.closeUid;
            if (r2 == 0) goto L12;
            r6.writeInt64(3, r2);
        L12:
            if (this.extend.equals("") == true) goto L14;
            r6.writeString(4, this.extend);
        L14:
            super.writeTo(r6);
        }
    }

    public static final class CloseLiveInterconnectResp extends h {
        private static volatile CloseLiveInterconnectResp[] _emptyArray;
        public int code;
        public String message;

        public CloseLiveInterconnectResp() {
            clear();
        }

        public static CloseLiveInterconnectResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new CloseLiveInterconnectResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static CloseLiveInterconnectResp parseFrom(a r1) throws IOException {
            return new CloseLiveInterconnectResp().mergeFrom(r1);
        }

        public static CloseLiveInterconnectResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (CloseLiveInterconnectResp) h.mergeFrom(new CloseLiveInterconnectResp(), r1);
        }

        public CloseLiveInterconnectResp clear() {
            this.code = 0;
            this.message = "";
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
            if (this.message.equals("") == false) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public CloseLiveInterconnectResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L13;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L13:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r3.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r3.writeString(2, this.message);
        L8:
            super.writeTo(r3);
        }
    }

    public static final class ConnectTuple extends h {
        private static volatile ConnectTuple[] _emptyArray;
        public String streamRoomId;
        public long uid;

        public ConnectTuple() {
            clear();
        }

        public static ConnectTuple[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new ConnectTuple[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static ConnectTuple parseFrom(a r1) throws IOException {
            return new ConnectTuple().mergeFrom(r1);
        }

        public static ConnectTuple parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (ConnectTuple) h.mergeFrom(new ConnectTuple(), r1);
        }

        public ConnectTuple clear() {
            this.uid = 0;
            this.streamRoomId = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.uid;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L6:
            if (this.streamRoomId.equals("") == false) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeStringSize(2, this.streamRoomId);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public ConnectTuple mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L13;
            if (r0 != 8) goto L7;
            this.uid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.streamRoomId = r3.readString();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L13:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.uid;
            if (r0 == 0) goto L6;
            r6.writeInt64(1, r0);
        L6:
            if (this.streamRoomId.equals("") == true) goto L8;
            r6.writeString(2, this.streamRoomId);
        L8:
            super.writeTo(r6);
        }
    }

    public static final class DirectLiveInterconnectReq extends h {
        private static volatile DirectLiveInterconnectReq[] _emptyArray;
        public int businessType;
        public ConnectTuple[] connectTuples;
        public int mediaType;

        public DirectLiveInterconnectReq() {
            clear();
        }

        public static DirectLiveInterconnectReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new DirectLiveInterconnectReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static DirectLiveInterconnectReq parseFrom(a r1) throws IOException {
            return new DirectLiveInterconnectReq().mergeFrom(r1);
        }

        public static DirectLiveInterconnectReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (DirectLiveInterconnectReq) h.mergeFrom(new DirectLiveInterconnectReq(), r1);
        }

        public DirectLiveInterconnectReq clear() {
            this.connectTuples = ConnectTuple.emptyArray();
            this.businessType = 0;
            this.mediaType = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            ConnectTuple[] r1 = this.connectTuples;
            if (r1 != null) goto L5;
        L13:
            int r2 = this.businessType;
            if (r2 == 0) goto L16;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(2, r2);
        L16:
            int r3 = this.mediaType;
            if (r3 != 0) goto L19;
            return r0;
        L19:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(3, r3);
        L5:
            if (r1.length <= 0) goto L13;
            int r4 = 0;
        L7:
            ConnectTuple[] r5 = this.connectTuples;
            if (r4 >= r5.length) goto L13;
            ConnectTuple r6 = r5[r4];
            if (r6 == null) goto L12;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(1, r6);
        L12:
            r4 = r4 + 1;
            goto L7
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public DirectLiveInterconnectReq mergeFrom(a r6) throws IOException {
        L2:
            int r0 = r6.readTag();
            if (r0 == 0) goto L35;
            if (r0 != 10) goto L7;
            int r1 = k.getRepeatedFieldArrayLength(r6, 10);
            ConnectTuple[] r2 = this.connectTuples;
            if (r2 != null) goto L27;
            int r3 = 0;
        L28:
            int r4 = r1 + r3;
            ConnectTuple[] r5 = new ConnectTuple[r4];
            if (r3 == 0) goto L32;
            System.arraycopy(r2, 0, r5, 0, r3);
        L32:
            if (r3 >= (r4 - 1)) goto L34;
            ConnectTuple r7 = new ConnectTuple();
            r5[r3] = r7;
            r6.readMessage(r7);
            r6.readTag();
            r3 = r3 + 1;
            goto L32
        L34:
            ConnectTuple r8 = new ConnectTuple();
            r5[r3] = r8;
            r6.readMessage(r8);
            this.connectTuples = r5;
            goto L2
        L27:
            r3 = r2.length;
            goto L28
        L7:
            if (r0 != 16) goto L9;
            this.businessType = r6.readInt32();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            int r9 = r6.readInt32();
            if (r9 == 0) goto L22;
            if (r9 == 1) goto L22;
            if (r9 == 2) goto L22;
            if (r9 != 3) goto L2;
        L22:
            this.mediaType = r9;
            goto L2
        L11:
            if (k.parseUnknownField(r6, r0) == true) goto L2;
            return this;
        L35:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r4) throws IOException {
            ConnectTuple[] r0 = this.connectTuples;
            if (r0 != null) goto L5;
        L13:
            int r1 = this.businessType;
            if (r1 == 0) goto L16;
            r4.writeInt32(2, r1);
        L16:
            int r2 = this.mediaType;
            if (r2 == 0) goto L19;
            r4.writeInt32(3, r2);
        L19:
            super.writeTo(r4);
            return;
        L5:
            if (r0.length <= 0) goto L13;
            int r3 = 0;
        L7:
            ConnectTuple[] r5 = this.connectTuples;
            if (r3 >= r5.length) goto L13;
            ConnectTuple r6 = r5[r3];
            if (r6 == null) goto L12;
            r4.writeMessage(1, r6);
        L12:
            r3 = r3 + 1;
            goto L7
        }
    }

    public static final class DirectLiveInterconnectResp extends h {
        private static volatile DirectLiveInterconnectResp[] _emptyArray;
        public int code;
        public String message;

        public DirectLiveInterconnectResp() {
            clear();
        }

        public static DirectLiveInterconnectResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new DirectLiveInterconnectResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static DirectLiveInterconnectResp parseFrom(a r1) throws IOException {
            return new DirectLiveInterconnectResp().mergeFrom(r1);
        }

        public static DirectLiveInterconnectResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (DirectLiveInterconnectResp) h.mergeFrom(new DirectLiveInterconnectResp(), r1);
        }

        public DirectLiveInterconnectResp clear() {
            this.code = 0;
            this.message = "";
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
            if (this.message.equals("") == false) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public DirectLiveInterconnectResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L13;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L13:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r3.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r3.writeString(2, this.message);
        L8:
            super.writeTo(r3);
        }
    }

    public static final class GetApplyConnectListReq extends h {
        private static volatile GetApplyConnectListReq[] _emptyArray;
        public long anchorUid;
        public int businessType;
        public long sid;

        public GetApplyConnectListReq() {
            clear();
        }

        public static GetApplyConnectListReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetApplyConnectListReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetApplyConnectListReq parseFrom(a r1) throws IOException {
            return new GetApplyConnectListReq().mergeFrom(r1);
        }

        public static GetApplyConnectListReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetApplyConnectListReq) h.mergeFrom(new GetApplyConnectListReq(), r1);
        }

        public GetApplyConnectListReq clear() {
            this.anchorUid = 0;
            this.sid = 0;
            this.businessType = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.anchorUid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            long r2 = this.sid;
            if (r2 == 0) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(2, r2);
        L8:
            int r3 = this.businessType;
            if (r3 != 0) goto L11;
            return r0;
        L11:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(3, r3);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetApplyConnectListReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L16;
            if (r0 != 8) goto L7;
            this.anchorUid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.sid = r3.readInt64();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            this.businessType = r3.readInt32();
            goto L2
        L11:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L16:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.anchorUid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            long r1 = this.sid;
            if (r1 == 0) goto L8;
            r6.writeInt64(2, r1);
        L8:
            int r2 = this.businessType;
            if (r2 == 0) goto L11;
            r6.writeInt32(3, r2);
        L11:
            super.writeTo(r6);
        }
    }

    public static final class GetApplyConnectListResp extends h {
        private static volatile GetApplyConnectListResp[] _emptyArray;
        public LiveInterconnectInfo[] applyList;
        public int code;
        public String message;

        public GetApplyConnectListResp() {
            clear();
        }

        public static GetApplyConnectListResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetApplyConnectListResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetApplyConnectListResp parseFrom(a r1) throws IOException {
            return new GetApplyConnectListResp().mergeFrom(r1);
        }

        public static GetApplyConnectListResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetApplyConnectListResp) h.mergeFrom(new GetApplyConnectListResp(), r1);
        }

        public GetApplyConnectListResp clear() {
            this.code = 0;
            this.message = "";
            this.applyList = LiveInterconnectInfo.emptyArray();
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
            LiveInterconnectInfo[] r2 = this.applyList;
            if (r2 != null) goto L11;
        L19:
            return r0;
        L11:
            if (r2.length <= 0) goto L19;
            int r3 = 0;
        L13:
            LiveInterconnectInfo[] r4 = this.applyList;
            if (r3 >= r4.length) goto L19;
            LiveInterconnectInfo r5 = r4[r3];
            if (r5 == null) goto L18;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(3, r5);
        L18:
            r3 = r3 + 1;
            goto L13
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetApplyConnectListResp mergeFrom(a r6) throws IOException {
        L2:
            int r0 = r6.readTag();
            if (r0 == 0) goto L26;
            if (r0 != 8) goto L7;
            this.code = r6.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r6.readString();
            goto L2
        L9:
            if (r0 != 26) goto L11;
            int r1 = k.getRepeatedFieldArrayLength(r6, 26);
            LiveInterconnectInfo[] r2 = this.applyList;
            if (r2 != null) goto L16;
            int r3 = 0;
        L17:
            int r4 = r1 + r3;
            LiveInterconnectInfo[] r5 = new LiveInterconnectInfo[r4];
            if (r3 == 0) goto L21;
            System.arraycopy(r2, 0, r5, 0, r3);
        L21:
            if (r3 >= (r4 - 1)) goto L23;
            LiveInterconnectInfo r7 = new LiveInterconnectInfo();
            r5[r3] = r7;
            r6.readMessage(r7);
            r6.readTag();
            r3 = r3 + 1;
            goto L21
        L23:
            LiveInterconnectInfo r8 = new LiveInterconnectInfo();
            r5[r3] = r8;
            r6.readMessage(r8);
            this.applyList = r5;
            goto L2
        L16:
            r3 = r2.length;
            goto L17
        L11:
            if (k.parseUnknownField(r6, r0) == true) goto L2;
            return this;
        L26:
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
            LiveInterconnectInfo[] r1 = this.applyList;
            if (r1 != null) goto L11;
        L19:
            super.writeTo(r4);
            return;
        L11:
            if (r1.length <= 0) goto L19;
            int r2 = 0;
        L13:
            LiveInterconnectInfo[] r3 = this.applyList;
            if (r2 >= r3.length) goto L19;
            LiveInterconnectInfo r5 = r3[r2];
            if (r5 == null) goto L18;
            r4.writeMessage(3, r5);
        L18:
            r2 = r2 + 1;
            goto L13
        }
    }

    public static final class GetInterconnectUserListReq extends h {
        private static volatile GetInterconnectUserListReq[] _emptyArray;
        public int businessType;
        public long sid;

        public GetInterconnectUserListReq() {
            clear();
        }

        public static GetInterconnectUserListReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetInterconnectUserListReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetInterconnectUserListReq parseFrom(a r1) throws IOException {
            return new GetInterconnectUserListReq().mergeFrom(r1);
        }

        public static GetInterconnectUserListReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetInterconnectUserListReq) h.mergeFrom(new GetInterconnectUserListReq(), r1);
        }

        public GetInterconnectUserListReq clear() {
            this.sid = 0;
            this.businessType = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.sid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            int r2 = this.businessType;
            if (r2 != 0) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(2, r2);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetInterconnectUserListReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L13;
            if (r0 != 8) goto L7;
            this.sid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.businessType = r3.readInt32();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L13:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.sid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            int r1 = this.businessType;
            if (r1 == 0) goto L8;
            r6.writeInt32(2, r1);
        L8:
            super.writeTo(r6);
        }
    }

    public static final class GetInterconnectUserListResp extends h {
        private static volatile GetInterconnectUserListResp[] _emptyArray;
        public int code;
        public LiveInterconnectInfo[] connectInfoUserList;
        public String message;

        public GetInterconnectUserListResp() {
            clear();
        }

        public static GetInterconnectUserListResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetInterconnectUserListResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetInterconnectUserListResp parseFrom(a r1) throws IOException {
            return new GetInterconnectUserListResp().mergeFrom(r1);
        }

        public static GetInterconnectUserListResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetInterconnectUserListResp) h.mergeFrom(new GetInterconnectUserListResp(), r1);
        }

        public GetInterconnectUserListResp clear() {
            this.code = 0;
            this.message = "";
            this.connectInfoUserList = LiveInterconnectInfo.emptyArray();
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
            LiveInterconnectInfo[] r2 = this.connectInfoUserList;
            if (r2 != null) goto L11;
        L19:
            return r0;
        L11:
            if (r2.length <= 0) goto L19;
            int r3 = 0;
        L13:
            LiveInterconnectInfo[] r4 = this.connectInfoUserList;
            if (r3 >= r4.length) goto L19;
            LiveInterconnectInfo r5 = r4[r3];
            if (r5 == null) goto L18;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(3, r5);
        L18:
            r3 = r3 + 1;
            goto L13
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetInterconnectUserListResp mergeFrom(a r6) throws IOException {
        L2:
            int r0 = r6.readTag();
            if (r0 == 0) goto L26;
            if (r0 != 8) goto L7;
            this.code = r6.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r6.readString();
            goto L2
        L9:
            if (r0 != 26) goto L11;
            int r1 = k.getRepeatedFieldArrayLength(r6, 26);
            LiveInterconnectInfo[] r2 = this.connectInfoUserList;
            if (r2 != null) goto L16;
            int r3 = 0;
        L17:
            int r4 = r1 + r3;
            LiveInterconnectInfo[] r5 = new LiveInterconnectInfo[r4];
            if (r3 == 0) goto L21;
            System.arraycopy(r2, 0, r5, 0, r3);
        L21:
            if (r3 >= (r4 - 1)) goto L23;
            LiveInterconnectInfo r7 = new LiveInterconnectInfo();
            r5[r3] = r7;
            r6.readMessage(r7);
            r6.readTag();
            r3 = r3 + 1;
            goto L21
        L23:
            LiveInterconnectInfo r8 = new LiveInterconnectInfo();
            r5[r3] = r8;
            r6.readMessage(r8);
            this.connectInfoUserList = r5;
            goto L2
        L16:
            r3 = r2.length;
            goto L17
        L11:
            if (k.parseUnknownField(r6, r0) == true) goto L2;
            return this;
        L26:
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
            LiveInterconnectInfo[] r1 = this.connectInfoUserList;
            if (r1 != null) goto L11;
        L19:
            super.writeTo(r4);
            return;
        L11:
            if (r1.length <= 0) goto L19;
            int r2 = 0;
        L13:
            LiveInterconnectInfo[] r3 = this.connectInfoUserList;
            if (r2 >= r3.length) goto L19;
            LiveInterconnectInfo r5 = r3[r2];
            if (r5 == null) goto L18;
            r4.writeMessage(3, r5);
        L18:
            r2 = r2 + 1;
            goto L13
        }
    }

    public static final class GetInviteSwitchReq extends h {
        private static volatile GetInviteSwitchReq[] _emptyArray;
        public long anchorUid;
        public int businessType;
        public long sid;

        public GetInviteSwitchReq() {
            clear();
        }

        public static GetInviteSwitchReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetInviteSwitchReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetInviteSwitchReq parseFrom(a r1) throws IOException {
            return new GetInviteSwitchReq().mergeFrom(r1);
        }

        public static GetInviteSwitchReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetInviteSwitchReq) h.mergeFrom(new GetInviteSwitchReq(), r1);
        }

        public GetInviteSwitchReq clear() {
            this.sid = 0;
            this.anchorUid = 0;
            this.businessType = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.sid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            long r2 = this.anchorUid;
            if (r2 == 0) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(2, r2);
        L8:
            int r3 = this.businessType;
            if (r3 != 0) goto L11;
            return r0;
        L11:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(3, r3);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetInviteSwitchReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L16;
            if (r0 != 8) goto L7;
            this.sid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.anchorUid = r3.readInt64();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            this.businessType = r3.readInt32();
            goto L2
        L11:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L16:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.sid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            long r1 = this.anchorUid;
            if (r1 == 0) goto L8;
            r6.writeInt64(2, r1);
        L8:
            int r2 = this.businessType;
            if (r2 == 0) goto L11;
            r6.writeInt32(3, r2);
        L11:
            super.writeTo(r6);
        }
    }

    public static final class GetInviteSwitchResp extends h {
        private static volatile GetInviteSwitchResp[] _emptyArray;
        public int code;
        public String message;
        public boolean switchFlag;

        public GetInviteSwitchResp() {
            clear();
        }

        public static GetInviteSwitchResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetInviteSwitchResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetInviteSwitchResp parseFrom(a r1) throws IOException {
            return new GetInviteSwitchResp().mergeFrom(r1);
        }

        public static GetInviteSwitchResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetInviteSwitchResp) h.mergeFrom(new GetInviteSwitchResp(), r1);
        }

        public GetInviteSwitchResp clear() {
            this.code = 0;
            this.message = "";
            this.switchFlag = false;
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
            boolean r2 = this.switchFlag;
            if (r2 == true) goto L11;
            return r0;
        L11:
            return r0 + CodedOutputByteBufferNano.computeBoolSize(3, r2);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetInviteSwitchResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L16;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            this.switchFlag = r3.readBool();
            goto L2
        L11:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L16:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r3.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r3.writeString(2, this.message);
        L8:
            boolean r1 = this.switchFlag;
            if (r1 == false) goto L11;
            r3.writeBool(3, r1);
        L11:
            super.writeTo(r3);
        }
    }

    public static final class GetLiveInterconnectingInfosReq extends h {
        private static volatile GetLiveInterconnectingInfosReq[] _emptyArray;
        public long anchorUid;
        public long sid;

        public GetLiveInterconnectingInfosReq() {
            clear();
        }

        public static GetLiveInterconnectingInfosReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetLiveInterconnectingInfosReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetLiveInterconnectingInfosReq parseFrom(a r1) throws IOException {
            return new GetLiveInterconnectingInfosReq().mergeFrom(r1);
        }

        public static GetLiveInterconnectingInfosReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetLiveInterconnectingInfosReq) h.mergeFrom(new GetLiveInterconnectingInfosReq(), r1);
        }

        public GetLiveInterconnectingInfosReq clear() {
            this.anchorUid = 0;
            this.sid = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.anchorUid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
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
        public GetLiveInterconnectingInfosReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L13;
            if (r0 != 8) goto L7;
            this.anchorUid = r3.readInt64();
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
            long r0 = this.anchorUid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            long r1 = this.sid;
            if (r1 == 0) goto L8;
            r6.writeInt64(2, r1);
        L8:
            super.writeTo(r6);
        }
    }

    public static final class GetLiveInterconnectingInfosResp extends h {
        private static volatile GetLiveInterconnectingInfosResp[] _emptyArray;
        public int code;
        public LiveInterconnectingInfo liveInterconnectingInfo;
        public String message;

        public GetLiveInterconnectingInfosResp() {
            clear();
        }

        public static GetLiveInterconnectingInfosResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetLiveInterconnectingInfosResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetLiveInterconnectingInfosResp parseFrom(a r1) throws IOException {
            return new GetLiveInterconnectingInfosResp().mergeFrom(r1);
        }

        public static GetLiveInterconnectingInfosResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetLiveInterconnectingInfosResp) h.mergeFrom(new GetLiveInterconnectingInfosResp(), r1);
        }

        public GetLiveInterconnectingInfosResp clear() {
            this.code = 0;
            this.message = "";
            this.liveInterconnectingInfo = null;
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
            LiveInterconnectingInfo r2 = this.liveInterconnectingInfo;
            if (r2 != null) goto L11;
            return r0;
        L11:
            return r0 + CodedOutputByteBufferNano.computeMessageSize(3, r2);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetLiveInterconnectingInfosResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L19;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (r0 != 26) goto L11;
            if (this.liveInterconnectingInfo != null) goto L16;
            this.liveInterconnectingInfo = new LiveInterconnectingInfo();
        L16:
            r3.readMessage(this.liveInterconnectingInfo);
            goto L2
        L11:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L19:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r3.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r3.writeString(2, this.message);
        L8:
            LiveInterconnectingInfo r1 = this.liveInterconnectingInfo;
            if (r1 == null) goto L11;
            r3.writeMessage(3, r1);
        L11:
            super.writeTo(r3);
        }
    }

    public static final class InviteHeartbeatReq extends h {
        private static volatile InviteHeartbeatReq[] _emptyArray;
        public int businessType;
        public long inviteSessionId;
        public int inviteType;
        public long sid;

        public InviteHeartbeatReq() {
            clear();
        }

        public static InviteHeartbeatReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new InviteHeartbeatReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static InviteHeartbeatReq parseFrom(a r1) throws IOException {
            return new InviteHeartbeatReq().mergeFrom(r1);
        }

        public static InviteHeartbeatReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (InviteHeartbeatReq) h.mergeFrom(new InviteHeartbeatReq(), r1);
        }

        public InviteHeartbeatReq clear() {
            this.sid = 0;
            this.businessType = 0;
            this.inviteType = 0;
            this.inviteSessionId = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.sid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            int r2 = this.businessType;
            if (r2 == 0) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(2, r2);
        L8:
            int r3 = this.inviteType;
            if (r3 == 0) goto L11;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(3, r3);
        L11:
            long r4 = this.inviteSessionId;
            if (r4 != 0) goto L14;
            return r0;
        L14:
            return r0 + CodedOutputByteBufferNano.computeInt64Size(4, r4);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public InviteHeartbeatReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L28;
            if (r0 != 8) goto L7;
            this.sid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.businessType = r3.readInt32();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            int r1 = r3.readInt32();
            if (r1 == 0) goto L25;
            if (r1 == 1) goto L25;
            if (r1 == 2) goto L25;
            if (r1 != 3) goto L2;
        L25:
            this.inviteType = r1;
            goto L2
        L11:
            if (r0 != 32) goto L13;
            this.inviteSessionId = r3.readInt64();
            goto L2
        L13:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L28:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.sid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            int r1 = this.businessType;
            if (r1 == 0) goto L8;
            r6.writeInt32(2, r1);
        L8:
            int r2 = this.inviteType;
            if (r2 == 0) goto L11;
            r6.writeInt32(3, r2);
        L11:
            long r3 = this.inviteSessionId;
            if (r3 == 0) goto L14;
            r6.writeInt64(4, r3);
        L14:
            super.writeTo(r6);
        }
    }

    public static final class InviteHeartbeatResp extends h {
        private static volatile InviteHeartbeatResp[] _emptyArray;
        public int code;
        public LiveInterconnectingInfo liveInterconnectingInfo;
        public String message;

        public InviteHeartbeatResp() {
            clear();
        }

        public static InviteHeartbeatResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new InviteHeartbeatResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static InviteHeartbeatResp parseFrom(a r1) throws IOException {
            return new InviteHeartbeatResp().mergeFrom(r1);
        }

        public static InviteHeartbeatResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (InviteHeartbeatResp) h.mergeFrom(new InviteHeartbeatResp(), r1);
        }

        public InviteHeartbeatResp clear() {
            this.code = 0;
            this.message = "";
            this.liveInterconnectingInfo = null;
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
            LiveInterconnectingInfo r2 = this.liveInterconnectingInfo;
            if (r2 != null) goto L11;
            return r0;
        L11:
            return r0 + CodedOutputByteBufferNano.computeMessageSize(3, r2);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public InviteHeartbeatResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L19;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (r0 != 26) goto L11;
            if (this.liveInterconnectingInfo != null) goto L16;
            this.liveInterconnectingInfo = new LiveInterconnectingInfo();
        L16:
            r3.readMessage(this.liveInterconnectingInfo);
            goto L2
        L11:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L19:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r3.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r3.writeString(2, this.message);
        L8:
            LiveInterconnectingInfo r1 = this.liveInterconnectingInfo;
            if (r1 == null) goto L11;
            r3.writeMessage(3, r1);
        L11:
            super.writeTo(r3);
        }
    }

    public static final class InviteLiveInterconnectReq extends h {
        private static volatile InviteLiveInterconnectReq[] _emptyArray;
        public int businessType;
        public String extend;
        public long inviteSessionId;
        public long inviteSid;
        public int inviteType;
        public long inviteUid;
        public boolean isCancelInvite;
        public int mediaType;
        public int position;
        public long sid;

        public InviteLiveInterconnectReq() {
            clear();
        }

        public static InviteLiveInterconnectReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new InviteLiveInterconnectReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static InviteLiveInterconnectReq parseFrom(a r1) throws IOException {
            return new InviteLiveInterconnectReq().mergeFrom(r1);
        }

        public static InviteLiveInterconnectReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (InviteLiveInterconnectReq) h.mergeFrom(new InviteLiveInterconnectReq(), r1);
        }

        public InviteLiveInterconnectReq clear() {
            this.sid = 0;
            this.inviteUid = 0;
            this.inviteSid = 0;
            this.inviteType = 0;
            this.isCancelInvite = false;
            this.businessType = 0;
            this.inviteSessionId = 0;
            this.extend = "";
            this.position = 0;
            this.mediaType = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.sid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            long r2 = this.inviteUid;
            if (r2 == 0) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(2, r2);
        L8:
            long r3 = this.inviteSid;
            if (r3 == 0) goto L11;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(3, r3);
        L11:
            int r4 = this.inviteType;
            if (r4 == 0) goto L14;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(4, r4);
        L14:
            boolean r5 = this.isCancelInvite;
            if (r5 == false) goto L17;
            r0 = r0 + CodedOutputByteBufferNano.computeBoolSize(5, r5);
        L17:
            int r6 = this.businessType;
            if (r6 == 0) goto L20;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(6, r6);
        L20:
            long r7 = this.inviteSessionId;
            if (r7 == 0) goto L24;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(7, r7);
        L24:
            if (this.extend.equals("") == true) goto L26;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(8, this.extend);
        L26:
            int r8 = this.position;
            if (r8 == 0) goto L29;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(9, r8);
        L29:
            int r9 = this.mediaType;
            if (r9 != 0) goto L32;
            return r0;
        L32:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(10, r9);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public InviteLiveInterconnectReq mergeFrom(a r5) throws IOException {
        L2:
            int r0 = r5.readTag();
            switch(r0) {
                case 0: goto L29;
                case 8: goto L28;
                case 16: goto L27;
                case 24: goto L26;
                case 32: goto L19;
                case 40: goto L18;
                case 48: goto L17;
                case 56: goto L16;
                case 66: goto L15;
                case 72: goto L14;
                case 80: goto L7;
                default: goto L5;
            };
        L7:
            int r1 = r5.readInt32();
            if (r1 == 0) goto L13;
            if (r1 == 1) goto L13;
            if (r1 == 2) goto L13;
            if (r1 != 3) goto L2;
        L13:
            this.mediaType = r1;
            goto L2
        L14:
            this.position = r5.readInt32();
            goto L2
        L15:
            this.extend = r5.readString();
            goto L2
        L16:
            this.inviteSessionId = r5.readInt64();
            goto L2
        L17:
            this.businessType = r5.readInt32();
            goto L2
        L18:
            this.isCancelInvite = r5.readBool();
            goto L2
        L19:
            int r2 = r5.readInt32();
            if (r2 == 0) goto L25;
            if (r2 == 1) goto L25;
            if (r2 == 2) goto L25;
            if (r2 != 3) goto L2;
        L25:
            this.inviteType = r2;
            goto L2
        L26:
            this.inviteSid = r5.readInt64();
            goto L2
        L27:
            this.inviteUid = r5.readInt64();
            goto L2
        L28:
            this.sid = r5.readInt64();
            goto L2
        L29:
            return this;
        L5:
            if (k.parseUnknownField(r5, r0) == true) goto L2;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.sid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            long r1 = this.inviteUid;
            if (r1 == 0) goto L8;
            r6.writeInt64(2, r1);
        L8:
            long r2 = this.inviteSid;
            if (r2 == 0) goto L11;
            r6.writeInt64(3, r2);
        L11:
            int r3 = this.inviteType;
            if (r3 == 0) goto L14;
            r6.writeInt32(4, r3);
        L14:
            boolean r4 = this.isCancelInvite;
            if (r4 == false) goto L17;
            r6.writeBool(5, r4);
        L17:
            int r5 = this.businessType;
            if (r5 == 0) goto L20;
            r6.writeInt32(6, r5);
        L20:
            long r7 = this.inviteSessionId;
            if (r7 == 0) goto L24;
            r6.writeInt64(7, r7);
        L24:
            if (this.extend.equals("") == true) goto L26;
            r6.writeString(8, this.extend);
        L26:
            int r8 = this.position;
            if (r8 == 0) goto L29;
            r6.writeInt32(9, r8);
        L29:
            int r9 = this.mediaType;
            if (r9 == 0) goto L32;
            r6.writeInt32(10, r9);
        L32:
            super.writeTo(r6);
        }
    }

    public static final class InviteLiveInterconnectResp extends h {
        private static volatile InviteLiveInterconnectResp[] _emptyArray;
        public int code;
        public String extend;
        public LiveInterconnectInfo inviteUserInfo;
        public String message;
        public int waitSeconds;

        public InviteLiveInterconnectResp() {
            clear();
        }

        public static InviteLiveInterconnectResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new InviteLiveInterconnectResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static InviteLiveInterconnectResp parseFrom(a r1) throws IOException {
            return new InviteLiveInterconnectResp().mergeFrom(r1);
        }

        public static InviteLiveInterconnectResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (InviteLiveInterconnectResp) h.mergeFrom(new InviteLiveInterconnectResp(), r1);
        }

        public InviteLiveInterconnectResp clear() {
            this.code = 0;
            this.message = "";
            this.inviteUserInfo = null;
            this.waitSeconds = 0;
            this.extend = "";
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
            LiveInterconnectInfo r2 = this.inviteUserInfo;
            if (r2 == null) goto L11;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(3, r2);
        L11:
            int r3 = this.waitSeconds;
            if (r3 == 0) goto L15;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(4, r3);
        L15:
            if (this.extend.equals("") == false) goto L17;
            return r0;
        L17:
            return r0 + CodedOutputByteBufferNano.computeStringSize(5, this.extend);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public InviteLiveInterconnectResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L25;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (r0 != 26) goto L11;
            if (this.inviteUserInfo != null) goto L22;
            this.inviteUserInfo = new LiveInterconnectInfo();
        L22:
            r3.readMessage(this.inviteUserInfo);
            goto L2
        L11:
            if (r0 != 32) goto L13;
            this.waitSeconds = r3.readInt32();
            goto L2
        L13:
            if (r0 != 42) goto L15;
            this.extend = r3.readString();
            goto L2
        L15:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L25:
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
            LiveInterconnectInfo r1 = this.inviteUserInfo;
            if (r1 == null) goto L11;
            r4.writeMessage(3, r1);
        L11:
            int r2 = this.waitSeconds;
            if (r2 == 0) goto L15;
            r4.writeInt32(4, r2);
        L15:
            if (this.extend.equals("") == true) goto L17;
            r4.writeString(5, this.extend);
        L17:
            super.writeTo(r4);
        }
    }

    public static final class InviteLiveInterconnectResultUnicast extends h {
        private static volatile InviteLiveInterconnectResultUnicast[] _emptyArray;
        public int businessType;
        public String extend;
        public LiveInterconnectInfo inviteUserInfo;
        public boolean isAccept;
        public int position;

        public InviteLiveInterconnectResultUnicast() {
            clear();
        }

        public static InviteLiveInterconnectResultUnicast[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new InviteLiveInterconnectResultUnicast[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static InviteLiveInterconnectResultUnicast parseFrom(a r1) throws IOException {
            return new InviteLiveInterconnectResultUnicast().mergeFrom(r1);
        }

        public static InviteLiveInterconnectResultUnicast parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (InviteLiveInterconnectResultUnicast) h.mergeFrom(new InviteLiveInterconnectResultUnicast(), r1);
        }

        public InviteLiveInterconnectResultUnicast clear() {
            this.isAccept = false;
            this.inviteUserInfo = null;
            this.businessType = 0;
            this.extend = "";
            this.position = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            boolean r1 = this.isAccept;
            if (r1 == false) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeBoolSize(1, r1);
        L5:
            LiveInterconnectInfo r2 = this.inviteUserInfo;
            if (r2 == null) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(2, r2);
        L8:
            int r3 = this.businessType;
            if (r3 == 0) goto L12;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(3, r3);
        L12:
            if (this.extend.equals("") == true) goto L14;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(4, this.extend);
        L14:
            int r4 = this.position;
            if (r4 != 0) goto L17;
            return r0;
        L17:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(5, r4);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public InviteLiveInterconnectResultUnicast mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L25;
            if (r0 != 8) goto L7;
            this.isAccept = r3.readBool();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            if (this.inviteUserInfo != null) goto L23;
            this.inviteUserInfo = new LiveInterconnectInfo();
        L23:
            r3.readMessage(this.inviteUserInfo);
            goto L2
        L9:
            if (r0 != 24) goto L11;
            this.businessType = r3.readInt32();
            goto L2
        L11:
            if (r0 != 34) goto L13;
            this.extend = r3.readString();
            goto L2
        L13:
            if (r0 != 40) goto L15;
            this.position = r3.readInt32();
            goto L2
        L15:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L25:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            boolean r0 = this.isAccept;
            if (r0 == false) goto L5;
            r3.writeBool(1, r0);
        L5:
            LiveInterconnectInfo r1 = this.inviteUserInfo;
            if (r1 == null) goto L8;
            r3.writeMessage(2, r1);
        L8:
            int r2 = this.businessType;
            if (r2 == 0) goto L12;
            r3.writeInt32(3, r2);
        L12:
            if (this.extend.equals("") == true) goto L14;
            r3.writeString(4, this.extend);
        L14:
            int r4 = this.position;
            if (r4 == 0) goto L17;
            r3.writeInt32(5, r4);
        L17:
            super.writeTo(r3);
        }
    }

    public static final class InviteLiveInterconnectUnicast extends h {
        private static volatile InviteLiveInterconnectUnicast[] _emptyArray;
        public int businessType;
        public String extend;
        public int inviteType;
        public LiveInterconnectInfo inviteUserInfo;
        public boolean isCancelInvite;
        public int liveBzType;
        public int mediaType;
        public int position;
        public String positionToken;
        public int timeoutSeconds;

        public InviteLiveInterconnectUnicast() {
            clear();
        }

        public static InviteLiveInterconnectUnicast[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new InviteLiveInterconnectUnicast[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static InviteLiveInterconnectUnicast parseFrom(a r1) throws IOException {
            return new InviteLiveInterconnectUnicast().mergeFrom(r1);
        }

        public static InviteLiveInterconnectUnicast parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (InviteLiveInterconnectUnicast) h.mergeFrom(new InviteLiveInterconnectUnicast(), r1);
        }

        public InviteLiveInterconnectUnicast clear() {
            this.inviteUserInfo = null;
            this.isCancelInvite = false;
            this.businessType = 0;
            this.inviteType = 0;
            this.timeoutSeconds = 0;
            this.extend = "";
            this.position = 0;
            this.positionToken = "";
            this.liveBzType = 0;
            this.mediaType = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            LiveInterconnectInfo r1 = this.inviteUserInfo;
            if (r1 == null) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(1, r1);
        L5:
            boolean r2 = this.isCancelInvite;
            if (r2 == false) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeBoolSize(2, r2);
        L8:
            int r3 = this.businessType;
            if (r3 == 0) goto L11;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(3, r3);
        L11:
            int r4 = this.inviteType;
            if (r4 == 0) goto L14;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(4, r4);
        L14:
            int r5 = this.timeoutSeconds;
            if (r5 == 0) goto L18;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(5, r5);
        L18:
            if (this.extend.equals("") == true) goto L20;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(6, this.extend);
        L20:
            int r6 = this.position;
            if (r6 == 0) goto L24;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(7, r6);
        L24:
            if (this.positionToken.equals("") == true) goto L26;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(8, this.positionToken);
        L26:
            int r7 = this.liveBzType;
            if (r7 == 0) goto L29;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(9, r7);
        L29:
            int r8 = this.mediaType;
            if (r8 != 0) goto L32;
            return r0;
        L32:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(10, r8);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public InviteLiveInterconnectUnicast mergeFrom(a r5) throws IOException {
        L2:
            int r0 = r5.readTag();
            switch(r0) {
                case 0: goto L32;
                case 10: goto L29;
                case 16: goto L27;
                case 24: goto L26;
                case 32: goto L19;
                case 40: goto L18;
                case 50: goto L17;
                case 56: goto L16;
                case 66: goto L15;
                case 72: goto L14;
                case 80: goto L7;
                default: goto L5;
            };
        L7:
            int r1 = r5.readInt32();
            if (r1 == 0) goto L13;
            if (r1 == 1) goto L13;
            if (r1 == 2) goto L13;
            if (r1 != 3) goto L2;
        L13:
            this.mediaType = r1;
            goto L2
        L14:
            this.liveBzType = r5.readInt32();
            goto L2
        L15:
            this.positionToken = r5.readString();
            goto L2
        L16:
            this.position = r5.readInt32();
            goto L2
        L17:
            this.extend = r5.readString();
            goto L2
        L18:
            this.timeoutSeconds = r5.readInt32();
            goto L2
        L19:
            int r2 = r5.readInt32();
            if (r2 == 0) goto L25;
            if (r2 == 1) goto L25;
            if (r2 == 2) goto L25;
            if (r2 != 3) goto L2;
        L25:
            this.inviteType = r2;
            goto L2
        L26:
            this.businessType = r5.readInt32();
            goto L2
        L27:
            this.isCancelInvite = r5.readBool();
            goto L2
        L29:
            if (this.inviteUserInfo != null) goto L31;
            this.inviteUserInfo = new LiveInterconnectInfo();
        L31:
            r5.readMessage(this.inviteUserInfo);
            goto L2
        L32:
            return this;
        L5:
            if (k.parseUnknownField(r5, r0) == true) goto L2;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r4) throws IOException {
            LiveInterconnectInfo r0 = this.inviteUserInfo;
            if (r0 == null) goto L5;
            r4.writeMessage(1, r0);
        L5:
            boolean r1 = this.isCancelInvite;
            if (r1 == false) goto L8;
            r4.writeBool(2, r1);
        L8:
            int r2 = this.businessType;
            if (r2 == 0) goto L11;
            r4.writeInt32(3, r2);
        L11:
            int r3 = this.inviteType;
            if (r3 == 0) goto L14;
            r4.writeInt32(4, r3);
        L14:
            int r5 = this.timeoutSeconds;
            if (r5 == 0) goto L18;
            r4.writeInt32(5, r5);
        L18:
            if (this.extend.equals("") == true) goto L20;
            r4.writeString(6, this.extend);
        L20:
            int r6 = this.position;
            if (r6 == 0) goto L24;
            r4.writeInt32(7, r6);
        L24:
            if (this.positionToken.equals("") == true) goto L26;
            r4.writeString(8, this.positionToken);
        L26:
            int r7 = this.liveBzType;
            if (r7 == 0) goto L29;
            r4.writeInt32(9, r7);
        L29:
            int r8 = this.mediaType;
            if (r8 == 0) goto L32;
            r4.writeInt32(10, r8);
        L32:
            super.writeTo(r4);
        }
    }

    public static final class InviteSwitchUpdateBroadcast extends h {
        private static volatile InviteSwitchUpdateBroadcast[] _emptyArray;
        public int businessType;
        public long liveUid;
        public boolean switchFlag;

        public InviteSwitchUpdateBroadcast() {
            clear();
        }

        public static InviteSwitchUpdateBroadcast[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new InviteSwitchUpdateBroadcast[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static InviteSwitchUpdateBroadcast parseFrom(a r1) throws IOException {
            return new InviteSwitchUpdateBroadcast().mergeFrom(r1);
        }

        public static InviteSwitchUpdateBroadcast parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (InviteSwitchUpdateBroadcast) h.mergeFrom(new InviteSwitchUpdateBroadcast(), r1);
        }

        public InviteSwitchUpdateBroadcast clear() {
            this.liveUid = 0;
            this.switchFlag = false;
            this.businessType = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.liveUid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            boolean r2 = this.switchFlag;
            if (r2 == false) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeBoolSize(2, r2);
        L8:
            int r3 = this.businessType;
            if (r3 != 0) goto L11;
            return r0;
        L11:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(3, r3);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public InviteSwitchUpdateBroadcast mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L16;
            if (r0 != 8) goto L7;
            this.liveUid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.switchFlag = r3.readBool();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            this.businessType = r3.readInt32();
            goto L2
        L11:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L16:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.liveUid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            boolean r1 = this.switchFlag;
            if (r1 == false) goto L8;
            r6.writeBool(2, r1);
        L8:
            int r2 = this.businessType;
            if (r2 == 0) goto L11;
            r6.writeInt32(3, r2);
        L11:
            super.writeTo(r6);
        }
    }

    public static final class LiveInterconnectEndUnicast extends h {
        private static volatile LiveInterconnectEndUnicast[] _emptyArray;
        public int businessType;
        public LiveInterconnectInfo[] updateConnectInfos;

        public LiveInterconnectEndUnicast() {
            clear();
        }

        public static LiveInterconnectEndUnicast[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new LiveInterconnectEndUnicast[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static LiveInterconnectEndUnicast parseFrom(a r1) throws IOException {
            return new LiveInterconnectEndUnicast().mergeFrom(r1);
        }

        public static LiveInterconnectEndUnicast parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (LiveInterconnectEndUnicast) h.mergeFrom(new LiveInterconnectEndUnicast(), r1);
        }

        public LiveInterconnectEndUnicast clear() {
            this.updateConnectInfos = LiveInterconnectInfo.emptyArray();
            this.businessType = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            LiveInterconnectInfo[] r1 = this.updateConnectInfos;
            if (r1 != null) goto L5;
        L13:
            int r2 = this.businessType;
            if (r2 != 0) goto L16;
            return r0;
        L16:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(2, r2);
        L5:
            if (r1.length <= 0) goto L13;
            int r3 = 0;
        L7:
            LiveInterconnectInfo[] r4 = this.updateConnectInfos;
            if (r3 >= r4.length) goto L13;
            LiveInterconnectInfo r5 = r4[r3];
            if (r5 == null) goto L12;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(1, r5);
        L12:
            r3 = r3 + 1;
            goto L7
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public LiveInterconnectEndUnicast mergeFrom(a r6) throws IOException {
        L2:
            int r0 = r6.readTag();
            if (r0 == 0) goto L23;
            if (r0 != 10) goto L7;
            int r1 = k.getRepeatedFieldArrayLength(r6, 10);
            LiveInterconnectInfo[] r2 = this.updateConnectInfos;
            if (r2 != null) goto L15;
            int r3 = 0;
        L16:
            int r4 = r1 + r3;
            LiveInterconnectInfo[] r5 = new LiveInterconnectInfo[r4];
            if (r3 == 0) goto L20;
            System.arraycopy(r2, 0, r5, 0, r3);
        L20:
            if (r3 >= (r4 - 1)) goto L22;
            LiveInterconnectInfo r7 = new LiveInterconnectInfo();
            r5[r3] = r7;
            r6.readMessage(r7);
            r6.readTag();
            r3 = r3 + 1;
            goto L20
        L22:
            LiveInterconnectInfo r8 = new LiveInterconnectInfo();
            r5[r3] = r8;
            r6.readMessage(r8);
            this.updateConnectInfos = r5;
            goto L2
        L15:
            r3 = r2.length;
            goto L16
        L7:
            if (r0 != 16) goto L9;
            this.businessType = r6.readInt32();
            goto L2
        L9:
            if (k.parseUnknownField(r6, r0) == true) goto L2;
            return this;
        L23:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r4) throws IOException {
            LiveInterconnectInfo[] r0 = this.updateConnectInfos;
            if (r0 != null) goto L5;
        L13:
            int r1 = this.businessType;
            if (r1 == 0) goto L16;
            r4.writeInt32(2, r1);
        L16:
            super.writeTo(r4);
            return;
        L5:
            if (r0.length <= 0) goto L13;
            int r2 = 0;
        L7:
            LiveInterconnectInfo[] r3 = this.updateConnectInfos;
            if (r2 >= r3.length) goto L13;
            LiveInterconnectInfo r5 = r3[r2];
            if (r5 == null) goto L12;
            r4.writeMessage(1, r5);
        L12:
            r2 = r2 + 1;
            goto L7
        }
    }

    public static final class LiveInterconnectHeartbeatReq extends h {
        private static volatile LiveInterconnectHeartbeatReq[] _emptyArray;
        public int businessType;
        public long sid;
        public int streamCount;

        public LiveInterconnectHeartbeatReq() {
            clear();
        }

        public static LiveInterconnectHeartbeatReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new LiveInterconnectHeartbeatReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static LiveInterconnectHeartbeatReq parseFrom(a r1) throws IOException {
            return new LiveInterconnectHeartbeatReq().mergeFrom(r1);
        }

        public static LiveInterconnectHeartbeatReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (LiveInterconnectHeartbeatReq) h.mergeFrom(new LiveInterconnectHeartbeatReq(), r1);
        }

        public LiveInterconnectHeartbeatReq clear() {
            this.sid = 0;
            this.streamCount = 0;
            this.businessType = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.sid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            int r2 = this.streamCount;
            if (r2 == 0) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(2, r2);
        L8:
            int r3 = this.businessType;
            if (r3 != 0) goto L11;
            return r0;
        L11:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(3, r3);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public LiveInterconnectHeartbeatReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L16;
            if (r0 != 8) goto L7;
            this.sid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.streamCount = r3.readInt32();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            this.businessType = r3.readInt32();
            goto L2
        L11:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L16:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.sid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            int r1 = this.streamCount;
            if (r1 == 0) goto L8;
            r6.writeInt32(2, r1);
        L8:
            int r2 = this.businessType;
            if (r2 == 0) goto L11;
            r6.writeInt32(3, r2);
        L11:
            super.writeTo(r6);
        }
    }

    public static final class LiveInterconnectHeartbeatResp extends h {
        private static volatile LiveInterconnectHeartbeatResp[] _emptyArray;
        public int businessType;
        public int code;
        public int connectStatus;
        public PeerConnectInfo[] connectingInfos;
        public String message;

        public LiveInterconnectHeartbeatResp() {
            clear();
        }

        public static LiveInterconnectHeartbeatResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new LiveInterconnectHeartbeatResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static LiveInterconnectHeartbeatResp parseFrom(a r1) throws IOException {
            return new LiveInterconnectHeartbeatResp().mergeFrom(r1);
        }

        public static LiveInterconnectHeartbeatResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (LiveInterconnectHeartbeatResp) h.mergeFrom(new LiveInterconnectHeartbeatResp(), r1);
        }

        public LiveInterconnectHeartbeatResp clear() {
            this.code = 0;
            this.message = "";
            this.connectStatus = 0;
            this.businessType = 0;
            this.connectingInfos = PeerConnectInfo.emptyArray();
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
            int r2 = this.connectStatus;
            if (r2 == 0) goto L11;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(3, r2);
        L11:
            int r3 = this.businessType;
            if (r3 == 0) goto L14;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(4, r3);
        L14:
            PeerConnectInfo[] r4 = this.connectingInfos;
            if (r4 != null) goto L17;
        L25:
            return r0;
        L17:
            if (r4.length <= 0) goto L25;
            int r5 = 0;
        L19:
            PeerConnectInfo[] r6 = this.connectingInfos;
            if (r5 >= r6.length) goto L25;
            PeerConnectInfo r7 = r6[r5];
            if (r7 == null) goto L24;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(5, r7);
        L24:
            r5 = r5 + 1;
            goto L19
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public LiveInterconnectHeartbeatResp mergeFrom(a r6) throws IOException {
        L2:
            int r0 = r6.readTag();
            if (r0 == 0) goto L32;
            if (r0 != 8) goto L7;
            this.code = r6.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r6.readString();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            this.connectStatus = r6.readInt32();
            goto L2
        L11:
            if (r0 != 32) goto L13;
            this.businessType = r6.readInt32();
            goto L2
        L13:
            if (r0 != 42) goto L15;
            int r1 = k.getRepeatedFieldArrayLength(r6, 42);
            PeerConnectInfo[] r2 = this.connectingInfos;
            if (r2 != null) goto L20;
            int r3 = 0;
        L21:
            int r4 = r1 + r3;
            PeerConnectInfo[] r5 = new PeerConnectInfo[r4];
            if (r3 == 0) goto L25;
            System.arraycopy(r2, 0, r5, 0, r3);
        L25:
            if (r3 >= (r4 - 1)) goto L27;
            PeerConnectInfo r7 = new PeerConnectInfo();
            r5[r3] = r7;
            r6.readMessage(r7);
            r6.readTag();
            r3 = r3 + 1;
            goto L25
        L27:
            PeerConnectInfo r8 = new PeerConnectInfo();
            r5[r3] = r8;
            r6.readMessage(r8);
            this.connectingInfos = r5;
            goto L2
        L20:
            r3 = r2.length;
            goto L21
        L15:
            if (k.parseUnknownField(r6, r0) == true) goto L2;
            return this;
        L32:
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
            int r1 = this.connectStatus;
            if (r1 == 0) goto L11;
            r4.writeInt32(3, r1);
        L11:
            int r2 = this.businessType;
            if (r2 == 0) goto L14;
            r4.writeInt32(4, r2);
        L14:
            PeerConnectInfo[] r3 = this.connectingInfos;
            if (r3 != null) goto L17;
        L25:
            super.writeTo(r4);
            return;
        L17:
            if (r3.length <= 0) goto L25;
            int r5 = 0;
        L19:
            PeerConnectInfo[] r6 = this.connectingInfos;
            if (r5 >= r6.length) goto L25;
            PeerConnectInfo r7 = r6[r5];
            if (r7 == null) goto L24;
            r4.writeMessage(5, r7);
        L24:
            r5 = r5 + 1;
            goto L19
        }
    }

    public static final class LiveInterconnectInfo extends h {
        private static volatile LiveInterconnectInfo[] _emptyArray;
        public int businessType;
        public int clientStreamStatus;
        public String extend;
        public int liveStatus;
        public int mediaType;
        public LivePositionInfo positionInfo;
        public long sid;
        public LpfUser.UserInfo user;

        public LiveInterconnectInfo() {
            clear();
        }

        public static LiveInterconnectInfo[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new LiveInterconnectInfo[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static LiveInterconnectInfo parseFrom(a r1) throws IOException {
            return new LiveInterconnectInfo().mergeFrom(r1);
        }

        public static LiveInterconnectInfo parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (LiveInterconnectInfo) h.mergeFrom(new LiveInterconnectInfo(), r1);
        }

        public LiveInterconnectInfo clear() {
            this.sid = 0;
            this.user = null;
            this.businessType = 0;
            this.extend = "";
            this.liveStatus = 0;
            this.positionInfo = null;
            this.mediaType = 0;
            this.clientStreamStatus = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.sid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            LpfUser.UserInfo r2 = this.user;
            if (r2 == null) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(2, r2);
        L8:
            int r3 = this.businessType;
            if (r3 == 0) goto L12;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(3, r3);
        L12:
            if (this.extend.equals("") == true) goto L14;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(4, this.extend);
        L14:
            int r4 = this.liveStatus;
            if (r4 == 0) goto L17;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(5, r4);
        L17:
            LivePositionInfo r5 = this.positionInfo;
            if (r5 == null) goto L20;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(6, r5);
        L20:
            int r6 = this.mediaType;
            if (r6 == 0) goto L23;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(7, r6);
        L23:
            int r7 = this.clientStreamStatus;
            if (r7 != 0) goto L26;
            return r0;
        L26:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(8, r7);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public LiveInterconnectInfo mergeFrom(a r5) throws IOException {
        L2:
            int r0 = r5.readTag();
            if (r0 == 0) goto L54;
            if (r0 != 8) goto L7;
            this.sid = r5.readInt64();
            goto L2
        L7:
            if (r0 == 18) goto L49;
            if (r0 != 24) goto L11;
            this.businessType = r5.readInt32();
            goto L2
        L11:
            if (r0 != 34) goto L13;
            this.extend = r5.readString();
            goto L2
        L13:
            if (r0 != 40) goto L15;
            int r1 = r5.readInt32();
            if (r1 == 0) goto L45;
            if (r1 != 1) goto L2;
        L45:
            this.liveStatus = r1;
            goto L2
        L15:
            if (r0 != 50) goto L17;
            if (this.positionInfo != null) goto L40;
            this.positionInfo = new LivePositionInfo();
        L40:
            h r2 = this.positionInfo;
        L52:
            r5.readMessage(r2);
            goto L2
        L17:
            if (r0 != 56) goto L19;
            int r3 = r5.readInt32();
            if (r3 == 0) goto L36;
            if (r3 == 1) goto L36;
            if (r3 == 2) goto L36;
            if (r3 != 3) goto L2;
        L36:
            this.mediaType = r3;
            goto L2
        L19:
            if (r0 != 64) goto L21;
            int r4 = r5.readInt32();
            if (r4 == 0) goto L28;
            if (r4 == 1) goto L28;
            if (r4 != 2) goto L2;
        L28:
            this.clientStreamStatus = r4;
            goto L2
        L21:
            if (k.parseUnknownField(r5, r0) == true) goto L2;
            return this;
        L49:
            if (this.user != null) goto L51;
            this.user = new LpfUser.UserInfo();
        L51:
            r2 = this.user;
            goto L52
        L54:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.sid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            LpfUser.UserInfo r1 = this.user;
            if (r1 == null) goto L8;
            r6.writeMessage(2, r1);
        L8:
            int r2 = this.businessType;
            if (r2 == 0) goto L12;
            r6.writeInt32(3, r2);
        L12:
            if (this.extend.equals("") == true) goto L14;
            r6.writeString(4, this.extend);
        L14:
            int r3 = this.liveStatus;
            if (r3 == 0) goto L17;
            r6.writeInt32(5, r3);
        L17:
            LivePositionInfo r4 = this.positionInfo;
            if (r4 == null) goto L20;
            r6.writeMessage(6, r4);
        L20:
            int r5 = this.mediaType;
            if (r5 == 0) goto L23;
            r6.writeInt32(7, r5);
        L23:
            int r7 = this.clientStreamStatus;
            if (r7 == 0) goto L26;
            r6.writeInt32(8, r7);
        L26:
            super.writeTo(r6);
        }
    }

    public static final class LiveInterconnectResultBroadcast extends h {
        private static volatile LiveInterconnectResultBroadcast[] _emptyArray;
        public int businessType;
        public int connectStatus;
        public LiveInterconnectInfo[] connectingInfos;
        public LiveInterconnectInfo[] updateConnectInfos;

        public LiveInterconnectResultBroadcast() {
            clear();
        }

        public static LiveInterconnectResultBroadcast[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new LiveInterconnectResultBroadcast[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static LiveInterconnectResultBroadcast parseFrom(a r1) throws IOException {
            return new LiveInterconnectResultBroadcast().mergeFrom(r1);
        }

        public static LiveInterconnectResultBroadcast parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (LiveInterconnectResultBroadcast) h.mergeFrom(new LiveInterconnectResultBroadcast(), r1);
        }

        public LiveInterconnectResultBroadcast clear() {
            this.connectingInfos = LiveInterconnectInfo.emptyArray();
            this.updateConnectInfos = LiveInterconnectInfo.emptyArray();
            this.connectStatus = 0;
            this.businessType = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            LiveInterconnectInfo[] r1 = this.connectingInfos;
            int r2 = 0;
            if (r1 != null) goto L5;
        L13:
            LiveInterconnectInfo[] r3 = this.updateConnectInfos;
            if (r3 != null) goto L16;
        L23:
            int r4 = this.connectStatus;
            if (r4 == 0) goto L26;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(3, r4);
        L26:
            int r5 = this.businessType;
            if (r5 != 0) goto L29;
            return r0;
        L29:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(4, r5);
        L16:
            if (r3.length <= 0) goto L23;
        L17:
            LiveInterconnectInfo[] r6 = this.updateConnectInfos;
            if (r2 >= r6.length) goto L23;
            LiveInterconnectInfo r7 = r6[r2];
            if (r7 == null) goto L22;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(2, r7);
        L22:
            r2 = r2 + 1;
            goto L17
        L5:
            if (r1.length <= 0) goto L13;
            int r8 = 0;
        L7:
            LiveInterconnectInfo[] r9 = this.connectingInfos;
            if (r8 >= r9.length) goto L13;
            LiveInterconnectInfo r10 = r9[r8];
            if (r10 == null) goto L12;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(1, r10);
        L12:
            r8 = r8 + 1;
            goto L7
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public LiveInterconnectResultBroadcast mergeFrom(a r6) throws IOException {
        L2:
            int r0 = r6.readTag();
            if (r0 == 0) goto L39;
            if (r0 != 10) goto L7;
            int r1 = k.getRepeatedFieldArrayLength(r6, 10);
            LiveInterconnectInfo[] r2 = this.connectingInfos;
            if (r2 != null) goto L31;
            int r3 = 0;
        L32:
            int r4 = r1 + r3;
            LiveInterconnectInfo[] r5 = new LiveInterconnectInfo[r4];
            if (r3 == 0) goto L36;
            System.arraycopy(r2, 0, r5, 0, r3);
        L36:
            if (r3 >= (r4 - 1)) goto L38;
            LiveInterconnectInfo r7 = new LiveInterconnectInfo();
            r5[r3] = r7;
            r6.readMessage(r7);
            r6.readTag();
            r3 = r3 + 1;
            goto L36
        L38:
            LiveInterconnectInfo r8 = new LiveInterconnectInfo();
            r5[r3] = r8;
            r6.readMessage(r8);
            this.connectingInfos = r5;
            goto L2
        L31:
            r3 = r2.length;
            goto L32
        L7:
            if (r0 != 18) goto L9;
            int r9 = k.getRepeatedFieldArrayLength(r6, 18);
            LiveInterconnectInfo[] r10 = this.updateConnectInfos;
            if (r10 != null) goto L20;
            int r11 = 0;
        L21:
            int r12 = r9 + r11;
            LiveInterconnectInfo[] r13 = new LiveInterconnectInfo[r12];
            if (r11 == 0) goto L25;
            System.arraycopy(r10, 0, r13, 0, r11);
        L25:
            if (r11 >= (r12 - 1)) goto L27;
            LiveInterconnectInfo r14 = new LiveInterconnectInfo();
            r13[r11] = r14;
            r6.readMessage(r14);
            r6.readTag();
            r11 = r11 + 1;
            goto L25
        L27:
            LiveInterconnectInfo r15 = new LiveInterconnectInfo();
            r13[r11] = r15;
            r6.readMessage(r15);
            this.updateConnectInfos = r13;
            goto L2
        L20:
            r11 = r10.length;
            goto L21
        L9:
            if (r0 != 24) goto L11;
            this.connectStatus = r6.readInt32();
            goto L2
        L11:
            if (r0 != 32) goto L13;
            this.businessType = r6.readInt32();
            goto L2
        L13:
            if (k.parseUnknownField(r6, r0) == true) goto L2;
            return this;
        L39:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r5) throws IOException {
            LiveInterconnectInfo[] r0 = this.connectingInfos;
            int r1 = 0;
            if (r0 != null) goto L5;
        L13:
            LiveInterconnectInfo[] r2 = this.updateConnectInfos;
            if (r2 != null) goto L16;
        L23:
            int r3 = this.connectStatus;
            if (r3 == 0) goto L26;
            r5.writeInt32(3, r3);
        L26:
            int r4 = this.businessType;
            if (r4 == 0) goto L29;
            r5.writeInt32(4, r4);
        L29:
            super.writeTo(r5);
            return;
        L16:
            if (r2.length <= 0) goto L23;
        L17:
            LiveInterconnectInfo[] r6 = this.updateConnectInfos;
            if (r1 >= r6.length) goto L23;
            LiveInterconnectInfo r7 = r6[r1];
            if (r7 == null) goto L22;
            r5.writeMessage(2, r7);
        L22:
            r1 = r1 + 1;
            goto L17
        L5:
            if (r0.length <= 0) goto L13;
            int r8 = 0;
        L7:
            LiveInterconnectInfo[] r9 = this.connectingInfos;
            if (r8 >= r9.length) goto L13;
            LiveInterconnectInfo r10 = r9[r8];
            if (r10 == null) goto L12;
            r5.writeMessage(1, r10);
        L12:
            r8 = r8 + 1;
            goto L7
        }
    }

    public static final class LiveInterconnectingInfo extends h {
        private static volatile LiveInterconnectingInfo[] _emptyArray;
        public LiveInterconnectInfo[] connectInfos;

        public LiveInterconnectingInfo() {
            clear();
        }

        public static LiveInterconnectingInfo[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new LiveInterconnectingInfo[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static LiveInterconnectingInfo parseFrom(a r1) throws IOException {
            return new LiveInterconnectingInfo().mergeFrom(r1);
        }

        public static LiveInterconnectingInfo parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (LiveInterconnectingInfo) h.mergeFrom(new LiveInterconnectingInfo(), r1);
        }

        public LiveInterconnectingInfo clear() {
            this.connectInfos = LiveInterconnectInfo.emptyArray();
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            LiveInterconnectInfo[] r1 = this.connectInfos;
            if (r1 != null) goto L5;
        L13:
            return r0;
        L5:
            if (r1.length <= 0) goto L13;
            int r2 = 0;
        L7:
            LiveInterconnectInfo[] r3 = this.connectInfos;
            if (r2 >= r3.length) goto L13;
            LiveInterconnectInfo r4 = r3[r2];
            if (r4 == null) goto L12;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(1, r4);
        L12:
            r2 = r2 + 1;
            goto L7
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public LiveInterconnectingInfo mergeFrom(a r6) throws IOException {
        L2:
            int r0 = r6.readTag();
            if (r0 == 0) goto L20;
            if (r0 != 10) goto L7;
            int r1 = k.getRepeatedFieldArrayLength(r6, 10);
            LiveInterconnectInfo[] r2 = this.connectInfos;
            if (r2 != null) goto L12;
            int r3 = 0;
        L13:
            int r4 = r1 + r3;
            LiveInterconnectInfo[] r5 = new LiveInterconnectInfo[r4];
            if (r3 == 0) goto L17;
            System.arraycopy(r2, 0, r5, 0, r3);
        L17:
            if (r3 >= (r4 - 1)) goto L19;
            LiveInterconnectInfo r7 = new LiveInterconnectInfo();
            r5[r3] = r7;
            r6.readMessage(r7);
            r6.readTag();
            r3 = r3 + 1;
            goto L17
        L19:
            LiveInterconnectInfo r8 = new LiveInterconnectInfo();
            r5[r3] = r8;
            r6.readMessage(r8);
            this.connectInfos = r5;
            goto L2
        L12:
            r3 = r2.length;
            goto L13
        L7:
            if (k.parseUnknownField(r6, r0) == true) goto L2;
            return this;
        L20:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r4) throws IOException {
            LiveInterconnectInfo[] r0 = this.connectInfos;
            if (r0 != null) goto L5;
        L13:
            super.writeTo(r4);
            return;
        L5:
            if (r0.length <= 0) goto L13;
            int r1 = 0;
        L7:
            LiveInterconnectInfo[] r2 = this.connectInfos;
            if (r1 >= r2.length) goto L13;
            LiveInterconnectInfo r3 = r2[r1];
            if (r3 == null) goto L12;
            r4.writeMessage(1, r3);
        L12:
            r1 = r1 + 1;
            goto L7
        }
    }

    public static final class LivePositionInfo extends h {
        private static volatile LivePositionInfo[] _emptyArray;
        public int position;
        public int positionStatus;

        public LivePositionInfo() {
            clear();
        }

        public static LivePositionInfo[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new LivePositionInfo[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static LivePositionInfo parseFrom(a r1) throws IOException {
            return new LivePositionInfo().mergeFrom(r1);
        }

        public static LivePositionInfo parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (LivePositionInfo) h.mergeFrom(new LivePositionInfo(), r1);
        }

        public LivePositionInfo clear() {
            this.position = 0;
            this.positionStatus = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.position;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L5:
            int r2 = this.positionStatus;
            if (r2 != 0) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(2, r2);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public LivePositionInfo mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L13;
            if (r0 != 8) goto L7;
            this.position = r3.readInt32();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.positionStatus = r3.readInt32();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L13:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            int r0 = this.position;
            if (r0 == 0) goto L5;
            r3.writeInt32(1, r0);
        L5:
            int r1 = this.positionStatus;
            if (r1 == 0) goto L8;
            r3.writeInt32(2, r1);
        L8:
            super.writeTo(r3);
        }
    }

    public static final class OpLivePositionReq extends h {
        private static volatile OpLivePositionReq[] _emptyArray;
        public int opObject;
        public int opPosition;
        public int opType;
        public long opUid;
        public long sid;

        public OpLivePositionReq() {
            clear();
        }

        public static OpLivePositionReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new OpLivePositionReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static OpLivePositionReq parseFrom(a r1) throws IOException {
            return new OpLivePositionReq().mergeFrom(r1);
        }

        public static OpLivePositionReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (OpLivePositionReq) h.mergeFrom(new OpLivePositionReq(), r1);
        }

        public OpLivePositionReq clear() {
            this.sid = 0;
            this.opUid = 0;
            this.opPosition = 0;
            this.opObject = 0;
            this.opType = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.sid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            long r2 = this.opUid;
            if (r2 == 0) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(2, r2);
        L8:
            int r3 = this.opPosition;
            if (r3 == 0) goto L11;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(3, r3);
        L11:
            int r4 = this.opObject;
            if (r4 == 0) goto L14;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(4, r4);
        L14:
            int r5 = this.opType;
            if (r5 != 0) goto L17;
            return r0;
        L17:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(5, r5);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public OpLivePositionReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L27;
            if (r0 != 8) goto L7;
            this.sid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.opUid = r3.readInt64();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            this.opPosition = r3.readInt32();
            goto L2
        L11:
            if (r0 != 32) goto L13;
            int r1 = r3.readInt32();
            if (r1 == 0) goto L23;
            if (r1 != 1) goto L2;
        L23:
            this.opObject = r1;
            goto L2
        L13:
            if (r0 != 40) goto L15;
            this.opType = r3.readInt32();
            goto L2
        L15:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L27:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.sid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            long r1 = this.opUid;
            if (r1 == 0) goto L8;
            r6.writeInt64(2, r1);
        L8:
            int r2 = this.opPosition;
            if (r2 == 0) goto L11;
            r6.writeInt32(3, r2);
        L11:
            int r3 = this.opObject;
            if (r3 == 0) goto L14;
            r6.writeInt32(4, r3);
        L14:
            int r4 = this.opType;
            if (r4 == 0) goto L17;
            r6.writeInt32(5, r4);
        L17:
            super.writeTo(r6);
        }
    }

    public static final class OpLivePositionResp extends h {
        private static volatile OpLivePositionResp[] _emptyArray;
        public int code;
        public String message;

        public OpLivePositionResp() {
            clear();
        }

        public static OpLivePositionResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new OpLivePositionResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static OpLivePositionResp parseFrom(a r1) throws IOException {
            return new OpLivePositionResp().mergeFrom(r1);
        }

        public static OpLivePositionResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (OpLivePositionResp) h.mergeFrom(new OpLivePositionResp(), r1);
        }

        public OpLivePositionResp clear() {
            this.code = 0;
            this.message = "";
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
            if (this.message.equals("") == false) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public OpLivePositionResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L13;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L13:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r3.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r3.writeString(2, this.message);
        L8:
            super.writeTo(r3);
        }
    }

    public static final class PeerConnectInfo extends h {
        private static volatile PeerConnectInfo[] _emptyArray;
        public long sid;
        public long uid;

        public PeerConnectInfo() {
            clear();
        }

        public static PeerConnectInfo[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new PeerConnectInfo[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static PeerConnectInfo parseFrom(a r1) throws IOException {
            return new PeerConnectInfo().mergeFrom(r1);
        }

        public static PeerConnectInfo parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (PeerConnectInfo) h.mergeFrom(new PeerConnectInfo(), r1);
        }

        public PeerConnectInfo clear() {
            this.uid = 0;
            this.sid = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.uid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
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
        public PeerConnectInfo mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L13;
            if (r0 != 8) goto L7;
            this.uid = r3.readInt64();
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
            long r0 = this.uid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            long r1 = this.sid;
            if (r1 == 0) goto L8;
            r6.writeInt64(2, r1);
        L8:
            super.writeTo(r6);
        }
    }

    public static final class ReplyInviteLiveInterconnectReq extends h {
        private static volatile ReplyInviteLiveInterconnectReq[] _emptyArray;
        public int businessType;
        public String extend;
        public boolean isAccept;
        public boolean isAutoReject;
        public int mediaType;
        public int position;
        public LiveInterconnectInfo replyInviteUserInfo;
        public long sid;

        public ReplyInviteLiveInterconnectReq() {
            clear();
        }

        public static ReplyInviteLiveInterconnectReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new ReplyInviteLiveInterconnectReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static ReplyInviteLiveInterconnectReq parseFrom(a r1) throws IOException {
            return new ReplyInviteLiveInterconnectReq().mergeFrom(r1);
        }

        public static ReplyInviteLiveInterconnectReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (ReplyInviteLiveInterconnectReq) h.mergeFrom(new ReplyInviteLiveInterconnectReq(), r1);
        }

        public ReplyInviteLiveInterconnectReq clear() {
            this.sid = 0;
            this.isAccept = false;
            this.replyInviteUserInfo = null;
            this.businessType = 0;
            this.isAutoReject = false;
            this.position = 0;
            this.mediaType = 0;
            this.extend = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.sid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            boolean r2 = this.isAccept;
            if (r2 == false) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeBoolSize(2, r2);
        L8:
            LiveInterconnectInfo r3 = this.replyInviteUserInfo;
            if (r3 == null) goto L11;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(3, r3);
        L11:
            int r4 = this.businessType;
            if (r4 == 0) goto L14;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(4, r4);
        L14:
            boolean r5 = this.isAutoReject;
            if (r5 == false) goto L17;
            r0 = r0 + CodedOutputByteBufferNano.computeBoolSize(5, r5);
        L17:
            int r6 = this.position;
            if (r6 == 0) goto L20;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(6, r6);
        L20:
            int r7 = this.mediaType;
            if (r7 == 0) goto L24;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(7, r7);
        L24:
            if (this.extend.equals("") == false) goto L26;
            return r0;
        L26:
            return r0 + CodedOutputByteBufferNano.computeStringSize(8, this.extend);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public ReplyInviteLiveInterconnectReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L43;
            if (r0 != 8) goto L7;
            this.sid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.isAccept = r3.readBool();
            goto L2
        L9:
            if (r0 != 26) goto L11;
            if (this.replyInviteUserInfo != null) goto L40;
            this.replyInviteUserInfo = new LiveInterconnectInfo();
        L40:
            r3.readMessage(this.replyInviteUserInfo);
            goto L2
        L11:
            if (r0 != 32) goto L13;
            this.businessType = r3.readInt32();
            goto L2
        L13:
            if (r0 != 40) goto L15;
            this.isAutoReject = r3.readBool();
            goto L2
        L15:
            if (r0 != 48) goto L17;
            this.position = r3.readInt32();
            goto L2
        L17:
            if (r0 != 56) goto L19;
            int r1 = r3.readInt32();
            if (r1 == 0) goto L33;
            if (r1 == 1) goto L33;
            if (r1 == 2) goto L33;
            if (r1 != 3) goto L2;
        L33:
            this.mediaType = r1;
            goto L2
        L19:
            if (r0 != 66) goto L21;
            this.extend = r3.readString();
            goto L2
        L21:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L43:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.sid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            boolean r1 = this.isAccept;
            if (r1 == false) goto L8;
            r6.writeBool(2, r1);
        L8:
            LiveInterconnectInfo r2 = this.replyInviteUserInfo;
            if (r2 == null) goto L11;
            r6.writeMessage(3, r2);
        L11:
            int r3 = this.businessType;
            if (r3 == 0) goto L14;
            r6.writeInt32(4, r3);
        L14:
            boolean r4 = this.isAutoReject;
            if (r4 == false) goto L17;
            r6.writeBool(5, r4);
        L17:
            int r5 = this.position;
            if (r5 == 0) goto L20;
            r6.writeInt32(6, r5);
        L20:
            int r7 = this.mediaType;
            if (r7 == 0) goto L24;
            r6.writeInt32(7, r7);
        L24:
            if (this.extend.equals("") == true) goto L26;
            r6.writeString(8, this.extend);
        L26:
            super.writeTo(r6);
        }
    }

    public static final class ReplyInviteLiveInterconnectResp extends h {
        private static volatile ReplyInviteLiveInterconnectResp[] _emptyArray;
        public int code;
        public String extend;
        public LiveInterconnectInfo liveInterconnectInfo;
        public String message;

        public ReplyInviteLiveInterconnectResp() {
            clear();
        }

        public static ReplyInviteLiveInterconnectResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new ReplyInviteLiveInterconnectResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static ReplyInviteLiveInterconnectResp parseFrom(a r1) throws IOException {
            return new ReplyInviteLiveInterconnectResp().mergeFrom(r1);
        }

        public static ReplyInviteLiveInterconnectResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (ReplyInviteLiveInterconnectResp) h.mergeFrom(new ReplyInviteLiveInterconnectResp(), r1);
        }

        public ReplyInviteLiveInterconnectResp clear() {
            this.code = 0;
            this.message = "";
            this.extend = "";
            this.liveInterconnectInfo = null;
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
            if (this.message.equals("") == true) goto L9;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        L9:
            if (this.extend.equals("") == true) goto L11;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(3, this.extend);
        L11:
            LiveInterconnectInfo r2 = this.liveInterconnectInfo;
            if (r2 != null) goto L14;
            return r0;
        L14:
            return r0 + CodedOutputByteBufferNano.computeMessageSize(4, r2);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public ReplyInviteLiveInterconnectResp mergeFrom(a r3) throws IOException {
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
            if (r0 != 26) goto L11;
            this.extend = r3.readString();
            goto L2
        L11:
            if (r0 != 34) goto L13;
            if (this.liveInterconnectInfo != null) goto L18;
            this.liveInterconnectInfo = new LiveInterconnectInfo();
        L18:
            r3.readMessage(this.liveInterconnectInfo);
            goto L2
        L13:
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
            if (this.message.equals("") == true) goto L9;
            r4.writeString(2, this.message);
        L9:
            if (this.extend.equals("") == true) goto L11;
            r4.writeString(3, this.extend);
        L11:
            LiveInterconnectInfo r1 = this.liveInterconnectInfo;
            if (r1 == null) goto L14;
            r4.writeMessage(4, r1);
        L14:
            super.writeTo(r4);
        }
    }

    public static final class UpdateInviteSwitchReq extends h {
        private static volatile UpdateInviteSwitchReq[] _emptyArray;
        public int businessType;
        public long sid;
        public boolean switchFlag;

        public UpdateInviteSwitchReq() {
            clear();
        }

        public static UpdateInviteSwitchReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new UpdateInviteSwitchReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static UpdateInviteSwitchReq parseFrom(a r1) throws IOException {
            return new UpdateInviteSwitchReq().mergeFrom(r1);
        }

        public static UpdateInviteSwitchReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (UpdateInviteSwitchReq) h.mergeFrom(new UpdateInviteSwitchReq(), r1);
        }

        public UpdateInviteSwitchReq clear() {
            this.sid = 0;
            this.switchFlag = false;
            this.businessType = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.sid;
            if (r1 == 0) goto L5;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L5:
            boolean r2 = this.switchFlag;
            if (r2 == false) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeBoolSize(2, r2);
        L8:
            int r3 = this.businessType;
            if (r3 != 0) goto L11;
            return r0;
        L11:
            return r0 + CodedOutputByteBufferNano.computeInt32Size(3, r3);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public UpdateInviteSwitchReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L16;
            if (r0 != 8) goto L7;
            this.sid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 16) goto L9;
            this.switchFlag = r3.readBool();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            this.businessType = r3.readInt32();
            goto L2
        L11:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L16:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r6) throws IOException {
            long r0 = this.sid;
            if (r0 == 0) goto L5;
            r6.writeInt64(1, r0);
        L5:
            boolean r1 = this.switchFlag;
            if (r1 == false) goto L8;
            r6.writeBool(2, r1);
        L8:
            int r2 = this.businessType;
            if (r2 == 0) goto L11;
            r6.writeInt32(3, r2);
        L11:
            super.writeTo(r6);
        }
    }

    public static final class UpdateInviteSwitchResp extends h {
        private static volatile UpdateInviteSwitchResp[] _emptyArray;
        public int code;
        public String message;

        public UpdateInviteSwitchResp() {
            clear();
        }

        public static UpdateInviteSwitchResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new UpdateInviteSwitchResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static UpdateInviteSwitchResp parseFrom(a r1) throws IOException {
            return new UpdateInviteSwitchResp().mergeFrom(r1);
        }

        public static UpdateInviteSwitchResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (UpdateInviteSwitchResp) h.mergeFrom(new UpdateInviteSwitchResp(), r1);
        }

        public UpdateInviteSwitchResp clear() {
            this.code = 0;
            this.message = "";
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
            if (this.message.equals("") == false) goto L8;
            return r0;
        L8:
            return r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public UpdateInviteSwitchResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L13;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L13:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r3.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r3.writeString(2, this.message);
        L8:
            super.writeTo(r3);
        }
    }
}
