// 查询详情
// 查询列表接口
const getSugPage = (params) => {
    return $axios({
        url: '/sug/page',
        method: 'get',
        params
    })
}
const getSugPagead = (params) => {
    return $axios({
        url: '/sug/adminpage',
        method: 'get',
        params
    })
}
// 删除接口
const deletesug = (ids) => {
    return $axios({
        url: '/sug',
        method: 'delete',
        params: { ids }
    })
}

// 修改接口
const editsug = (params) => {
    return $axios({
        url: '/sug',
        method: 'put',
        data: { ...params }
    })
}

// 新增接口
const addsug = (params) => {
    return $axios({
        url: '/sug',
        method: 'post',
        data: { ...params }
    })
}

// 查询详情
const querysugById = (id) => {
    return $axios({
        url: `/sug/${id}`,
        method: 'get'
    })
}
