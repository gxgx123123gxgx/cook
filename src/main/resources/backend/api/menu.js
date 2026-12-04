// 查询列表接口
const getMenuPage = (params) => {
    return $axios({
        url: '/menu/page',
        method: 'get',
        params
    })
}

// 删除接口
const deleteMenu = (ids) => {
    return $axios({
        url: '/menu',
        method: 'delete',
        params: { ids }
    })
}

// 修改接口
const editMenu = (params) => {
    return $axios({
        url: '/menu',
        method: 'put',
        data: { ...params }
    })
}

// 新增接口
const addMenu = (params) => {
    return $axios({
        url: '/menu',
        method: 'post',
        data: { ...params }
    })
}

// 查询详情
const queryMenuById = (id) => {
    return $axios({
        url: `/menu/${id}`,
        method: 'get'
    })
}



// 文件down预览
const commonDownload = (params) => {
    return $axios({
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded; charset=UTF-8'
        },
        url: '/common/download',
        method: 'get',
        params
    })
}
// 获取食品谱列表
const getFoodList = (params) => {
    return $axios({
        url: '/food/list',
        method: 'get',
        params
    })
}

// 起用停用---批量起用停用接口
const dishStatusByStatus = (params) => {
    return $axios({
        url: `/menu/status/${params.status}`,
        method: 'post',
        params: { ids: params.id }
    })
}