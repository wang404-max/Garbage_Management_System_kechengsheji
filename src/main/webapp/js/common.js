// 通用工具函数
// 动态获取项目上下文路径
function getContextPath() {
    const path = window.location.pathname;
    const pathArray = path.split('/');
    // 如果路径是 /项目名/xxx.html，返回 /项目名
    if (pathArray.length > 1 && pathArray[1]) {
        return '/' + pathArray[1];
    }
    return '';
}

const CONTEXT_PATH = getContextPath();
const API_BASE = CONTEXT_PATH;

// 发送AJAX请求
function ajaxRequest(url, method, data, callback) {
    const xhr = new XMLHttpRequest();
    xhr.open(method, API_BASE + url, true);
    xhr.setRequestHeader('Content-Type', 'application/json');
    
    xhr.onreadystatechange = function() {
        if (xhr.readyState === 4) {
            if (xhr.status === 200) {
                try {
                    const response = JSON.parse(xhr.responseText);
                    if (callback) callback(response);
                } catch (e) {
                    console.error('解析响应失败:', e);
                    showAlert('服务器响应错误', 'error');
                }
            } else {
                showAlert('请求失败，状态码: ' + xhr.status, 'error');
            }
        }
    };
    
    if (data) {
        xhr.send(JSON.stringify(data));
    } else {
        xhr.send();
    }
}

// 显示提示信息
function showAlert(message, type = 'info') {
    const alertDiv = document.createElement('div');
    alertDiv.className = `alert alert-${type === 'error' ? 'error' : type === 'success' ? 'success' : 'info'}`;
    alertDiv.textContent = message;
    
    const container = document.querySelector('.container') || document.body;
    container.insertBefore(alertDiv, container.firstChild);
    
    setTimeout(() => {
        alertDiv.remove();
    }, 3000);
}

// 刷新验证码
function refreshCaptcha() {
    const captchaImg = document.getElementById('captchaImg');
    if (captchaImg) {
        captchaImg.src = CONTEXT_PATH + '/captcha?t=' + new Date().getTime();
    }
}

// 检查登录状态
function checkLogin() {
    ajaxRequest('/api/user/info', 'GET', null, function(response) {
        if (!response.success) {
            window.location.href = CONTEXT_PATH + '/login.html';
        } else {
            const userInfo = document.getElementById('userInfo');
            if (userInfo) {
                userInfo.textContent = response.data.username;
            }
            
            // 检查权限：如果管理员访问普通用户页面，重定向到管理员首页
            // 注意：checkLogin() 只在非管理员页面被调用，所以这里只需要检查管理员是否访问了普通用户页面
            const currentPath = window.location.pathname;
            if (response.data.role === 'admin' && !currentPath.includes('/admin/') && 
                !currentPath.includes('login.html') && !currentPath.includes('register.html') &&
                !currentPath.includes('profile.html') && !currentPath.includes('disabled.html')) {
                window.location.href = CONTEXT_PATH + '/admin/index.html';
                return;
            }
        }
    });
}

// 检查管理员权限
function checkAdminAccess(callback) {
    ajaxRequest('/api/user/info', 'GET', null, function(response) {
        if (!response.success) {
            window.location.href = CONTEXT_PATH + '/login.html';
            return;
        }
        if (response.data.role !== 'admin') {
            showAlert('权限不足，需要管理员权限！', 'error');
            setTimeout(function() {
                window.location.href = CONTEXT_PATH + '/home.html';
            }, 1500);
            return;
        }
        if (callback) callback(response.data);
    });
}

// 退出登录
function logout() {
    ajaxRequest('/api/user/logout', 'GET', null, function(response) {
        if (response.success) {
            window.location.href = CONTEXT_PATH + '/login.html';
        }
    });
}

// 格式化日期
function formatDate(dateStr) {
    if (!dateStr) return '-';
    const date = new Date(dateStr);
    return date.getFullYear() + '-' + 
           String(date.getMonth() + 1).padStart(2, '0') + '-' + 
           String(date.getDate()).padStart(2, '0') + ' ' +
           String(date.getHours()).padStart(2, '0') + ':' + 
           String(date.getMinutes()).padStart(2, '0');
}

// 修复页面中的资源路径
function fixResourcePaths() {
    const currentPath = window.location.pathname;
    const isAdminPage = currentPath.includes('/admin/');
    
    // 修复CSS链接
    const cssLinks = document.querySelectorAll('link[href]');
    cssLinks.forEach(link => {
        const href = link.getAttribute('href');
        if (href && href.startsWith('/') && !href.startsWith('http://') && !href.startsWith('https://') && !href.startsWith(CONTEXT_PATH)) {
            link.href = CONTEXT_PATH + href;
        }
    });
    
    // 修复JS脚本（排除已经加载的common.js）
    const jsScripts = document.querySelectorAll('script[src]');
    jsScripts.forEach(script => {
        const src = script.getAttribute('src');
        if (src && src.startsWith('/') && !src.startsWith('http://') && !src.startsWith('https://') && !src.startsWith(CONTEXT_PATH)) {
            script.src = CONTEXT_PATH + src;
        }
    });
    
    // 修复图片
    const images = document.querySelectorAll('img[src]');
    images.forEach(img => {
        const src = img.getAttribute('src');
        if (src && src.startsWith('/') && !src.startsWith('http://') && !src.startsWith('https://') && !src.startsWith(CONTEXT_PATH)) {
            img.src = CONTEXT_PATH + src;
        }
    });
    
    // 修复链接（管理员页面的链接确保指向管理员路径）
    const links = document.querySelectorAll('a[href]');
    links.forEach(link => {
        const href = link.getAttribute('href');
        if (href && !href.startsWith('http://') && !href.startsWith('https://') && !href.startsWith('#') && !href.startsWith('javascript:')) {
            // 如果是管理员页面，确保导航链接指向管理员路径
            if (isAdminPage && (href === '/home.html' || href === CONTEXT_PATH + '/home.html')) {
                // 如果是管理员页面，将 /home.html 转换为 /admin/index.html
                link.href = CONTEXT_PATH + '/admin/index.html';
            } else if (href.startsWith('/') && !href.startsWith(CONTEXT_PATH)) {
                link.href = CONTEXT_PATH + href;
            } else if (!href.startsWith('/')) {
                // 相对路径，保持不变
            }
        }
    });
}

// 打开模态框
function openModal(modalId) {
    const modal = document.getElementById(modalId);
    if (modal) {
        modal.style.display = 'block';
    }
}

// 关闭模态框
function closeModal(modalId) {
    const modal = document.getElementById(modalId);
    if (modal) {
        modal.style.display = 'none';
    }
}

// 页面加载完成后执行
document.addEventListener('DOMContentLoaded', function() {
    // 如果是需要登录的页面，检查登录状态和权限
    const currentPath = window.location.pathname;
    
    // 排除不需要权限检查的页面（注意：/admin/index.html 需要权限检查）
    const excludedPaths = ['/login.html', '/register.html', '/disabled.html'];
    // 排除根路径的index.html，但不排除/admin/index.html
    const isRootIndex = (currentPath === '/' || currentPath === '/index.html' || currentPath.endsWith('/index.html')) && !currentPath.includes('/admin/');
    const isExcluded = excludedPaths.some(path => currentPath.endsWith(path)) || isRootIndex;
    
    if (!isExcluded) {
        // 如果是管理员页面，使用checkAdminAccess
        if (currentPath.includes('/admin/')) {
            checkAdminAccess(function(user) {
                const userInfo = document.getElementById('userInfo');
                if (userInfo) {
                    userInfo.textContent = user.username;
                }
            });
        } else {
            checkLogin();
        }
    }
    
    // 修复所有相对路径的链接和资源
    fixResourcePaths();
    
    // 为管理员页面的所有链接添加保护，确保不会跳转到普通用户页面
    // 同时也为profile.html页面添加保护，如果用户是管理员，修改导航链接
    if (currentPath.includes('/admin/') || currentPath.includes('profile.html')) {
        // 检查用户角色
        ajaxRequest('/api/user/info', 'GET', null, function(response) {
            if (response && response.success && response.data && response.data.role === 'admin') {
                // 修复所有指向普通用户页面的链接
                const allLinks = document.querySelectorAll('a[href]');
                allLinks.forEach(link => {
                    let href = link.getAttribute('href');
                    if (!href) return;
                    
                    // 移除CONTEXT_PATH前缀以便统一处理
                    let normalizedHref = href;
                    if (href.startsWith(CONTEXT_PATH)) {
                        normalizedHref = href.substring(CONTEXT_PATH.length);
                    }
                    
                    // 如果链接指向普通用户页面，替换为管理员页面
                    if (normalizedHref === '/home.html' || normalizedHref.includes('/home.html')) {
                        link.setAttribute('href', CONTEXT_PATH + '/admin/index.html');
                        if (link.hasAttribute('data-href')) {
                            link.setAttribute('data-href', CONTEXT_PATH + '/admin/index.html');
                        }
                    } else if (normalizedHref === '/waste.html' || normalizedHref.includes('/waste.html')) {
                        link.setAttribute('href', CONTEXT_PATH + '/admin/waste.html');
                        if (link.hasAttribute('data-href')) {
                            link.setAttribute('data-href', CONTEXT_PATH + '/admin/waste.html');
                        }
                    } else if (normalizedHref === '/disposal.html' || normalizedHref.includes('/disposal.html')) {
                        link.setAttribute('href', CONTEXT_PATH + '/admin/records.html');
                        if (link.hasAttribute('data-href')) {
                            link.setAttribute('data-href', CONTEXT_PATH + '/admin/records.html');
                        }
                    } else if (normalizedHref === '/feedback.html' || normalizedHref.includes('/feedback.html')) {
                        link.setAttribute('href', CONTEXT_PATH + '/admin/feedback.html');
                        if (link.hasAttribute('data-href')) {
                            link.setAttribute('data-href', CONTEXT_PATH + '/admin/feedback.html');
                        }
                    }
                    
                    // 添加点击事件保护
                    link.addEventListener('click', function(e) {
                        let clickHref = this.getAttribute('href');
                        if (!clickHref) return true;
                        
                        // 移除CONTEXT_PATH前缀以便统一处理
                        let normalizedClickHref = clickHref;
                        if (clickHref.startsWith(CONTEXT_PATH)) {
                            normalizedClickHref = clickHref.substring(CONTEXT_PATH.length);
                        }
                        
                        // 如果链接指向普通用户页面，阻止并重定向到管理员页面
                        if (normalizedClickHref === '/home.html' || normalizedClickHref.includes('/home.html')) {
                            e.preventDefault();
                            window.location.href = CONTEXT_PATH + '/admin/index.html';
                            return false;
                        } else if (normalizedClickHref === '/waste.html' || normalizedClickHref.includes('/waste.html')) {
                            e.preventDefault();
                            window.location.href = CONTEXT_PATH + '/admin/waste.html';
                            return false;
                        } else if (normalizedClickHref === '/disposal.html' || normalizedClickHref.includes('/disposal.html')) {
                            e.preventDefault();
                            window.location.href = CONTEXT_PATH + '/admin/records.html';
                            return false;
                        } else if (normalizedClickHref === '/feedback.html' || normalizedClickHref.includes('/feedback.html')) {
                            e.preventDefault();
                            window.location.href = CONTEXT_PATH + '/admin/feedback.html';
                            return false;
                        }
                        return true;
                    });
                });
            }
        });
    }
    
    // 绑定验证码刷新
    const captchaImg = document.getElementById('captchaImg');
    if (captchaImg) {
        captchaImg.onclick = refreshCaptcha;
        refreshCaptcha();
    }
});

