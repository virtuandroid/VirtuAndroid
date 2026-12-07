package com.lody.virtual.client.hook.proxies.connectivity;

import android.content.Context;

import com.lody.virtual.client.hook.base.BinderInvocationProxy;
import com.lody.virtual.client.hook.base.ReplaceCallingPkgMethodProxy;

import mirror.android.net.IConnectivityManager;

/**
 * @author legency
 */
public class ConnectivityStub extends BinderInvocationProxy {

    public ConnectivityStub() {
        super(IConnectivityManager.Stub.asInterface, Context.CONNECTIVITY_SERVICE);
    }

    @Override
    protected void onBindMethods() {
        addMethodProxy(new ReplaceCallingPkgMethodProxy("getDefaultNetworkCapabilitiesForUser"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("getRedactedLinkPropertiesForPackage"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("getRedactedNetworkCapabilitiesForPackage"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("getNetworkCapabilities"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("requestRouteToHostAddress"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("requestNetwork"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("pendingRequestForNetwork"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("listenForNetwork"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("pendingListenForNetwork"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("registerConnectivityDiagnosticsCallback"));
        super.onBindMethods();
    }
}
